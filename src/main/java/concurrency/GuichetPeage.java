package concurrency;

import core.Peage;
import core.Vehicule;
import persistence.PassageDAO;

/**
 * Thread consommateur : retire un vehicule de la file, l'encaisse et
 * enregistre le passage en base. Plusieurs instances tournent en parallele.
 * Equipe responsable : Performance & Multithreading.
 */
public class GuichetPeage implements Runnable {

    private final int idGuichet;
    private final Peage peage;
    private final PassageDAO passageDAO;
    private volatile boolean actif = true;

    public GuichetPeage(int idGuichet, Peage peage, PassageDAO passageDAO) {
        this.idGuichet = idGuichet;
        this.peage = peage;
        this.passageDAO = passageDAO;
    }

    public void arreter() {
        actif = false;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("GuichetPeage-" + idGuichet);
        while (actif) {
            try {
                Vehicule v = peage.retirerVehicule();
                double montant = v.calculerTarif();
                peage.encaisser(v);
                passageDAO.enregistrerPassage(v, idGuichet, montant);
                // Notifie l'IHM une fois l'encaissement fait : c'est ICI
                // qu'on connait enfin idGuichet, pas dans Peage.
                peage.notifierVehiculeTraite(v, idGuichet);
                // La file a diminue et la caisse a grossi : rafraichit file + solde.
                peage.notifierFileChangee();
                Thread.sleep(v.tempsServiceMs());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                actif = false;
            }
        }
    }
}