package concurrency;

import core.Peage;
import persistence.PassageDAO;

import java.util.ArrayList;
import java.util.List;

/**
 * Orchestre le cycle de vie des threads de la simulation : un GenerateurTrafic
 * (producteur) et N GuichetPeage (consommateurs). C'est le point d'entree
 * unique demarrer()/arreter() appele par l'IHM (boutons Demarrer / Arreter),
 * pour que ni Main ni l'IHM n'aient a manipuler les Thread directement.
 * Equipe responsable : Performance & Multithreading.
 */
public class SimulateurPeage {

    private final Peage peage;
    private final PassageDAO passageDAO;

    private GenerateurTrafic generateur;
    private Thread threadGenerateur;
    private final List<GuichetPeage> guichets = new ArrayList<>();
    private final List<Thread> threadsGuichets = new ArrayList<>();
    private boolean enCours = false;

    public SimulateurPeage(Peage peage, PassageDAO passageDAO) {
        this.peage = peage;
        this.passageDAO = passageDAO;
    }

    /** Demarre le generateur + nbGuichets guichets. Sans effet si deja lance. */
    public synchronized void demarrer(int nbGuichets) {
        if (enCours) return;
        enCours = true;

        generateur = new GenerateurTrafic(peage);
        threadGenerateur = new Thread(generateur, "GenerateurTrafic");
        threadGenerateur.start();

        for (int i = 1; i <= nbGuichets; i++) {
            GuichetPeage guichet = new GuichetPeage(i, peage, passageDAO);
            Thread t = new Thread(guichet, "GuichetPeage-" + i);
            guichets.add(guichet);
            threadsGuichets.add(t);
            t.start();
        }
        System.out.printf("[Simulateur] Demarre avec %d guichet(s).%n", nbGuichets);
    }

    /**
     * Arrete proprement tous les threads. On appelle arreter() (drapeau
     * volatile) ET interrupt() : le drapeau seul ne suffit pas car un guichet
     * peut etre bloque dans wait() (file vide) ; l'interruption le reveille.
     * Sans effet si rien ne tourne. Relancable ensuite via demarrer().
     */
    public synchronized void arreter() {
        if (!enCours) return;
        enCours = false;

        generateur.arreter();
        threadGenerateur.interrupt();

        for (GuichetPeage g : guichets) {
            g.arreter();
        }
        for (Thread t : threadsGuichets) {
            t.interrupt();
        }
        guichets.clear();
        threadsGuichets.clear();
        System.out.println("[Simulateur] Arrete.");
    }
}
