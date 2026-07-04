package concurrency;

import core.Berline;
import core.Bus;
import core.Camion;
import core.Peage;
import core.Vehicule;

import java.util.Random;

public class GenerateurTrafic implements Runnable {

    private final Peage peage;
    private final Random random = new Random();
    private volatile boolean actif = true;
    private int compteur = 0;

    public GenerateurTrafic(Peage peage) {
        this.peage = peage;
    }

    public void arreter() {
        actif = false;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("GenerateurTrafic");
        while (actif) {
            try {
                int delai = 200 + random.nextInt(601);
                Thread.sleep(delai);
                Vehicule v = genererVehiculeAleatoire();
                peage.ajouterVehicule(v);
                // La file a grandi : on rafraichit l'IHM (hors verrou Peage).
                peage.notifierFileChangee();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                actif = false;
            }
        }
    }

    private Vehicule genererVehiculeAleatoire() {
        String immatriculation = "CM-" + String.format("%04d", compteur++);
        int type = random.nextInt(3);
        return switch (type) {
            case 0 -> new Camion(immatriculation);
            case 1 -> new Bus(immatriculation);
            case 2 -> new Berline(immatriculation);
            default -> new Berline(immatriculation);
        };
    }
}
