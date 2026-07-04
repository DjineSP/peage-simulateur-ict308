package ui;

import javax.swing.SwingUtilities;
import javax.swing.Timer;

import core.Berline;
import core.Bus;
import core.Camion;
import core.Peage;
import core.Vehicule;

import java.util.Random;

// DemoLauncher est une classe Java qui lance une démonstration de l'application de péage. Elle crée une instance de Peage, configure l'interface utilisateur principale (MainFrame) et simule l'arrivée et le traitement des véhicules à intervalles réguliers.
public class DemoLauncher {

    private static int compteurImmatriculation = 0;

    public static void main(String[] args) {
        Peage peage = new Peage();
        Random random = new Random();

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(peage);
            peage.addListener(frame);
            frame.setVisible(true);

            // Simule l'arrivée de véhicules toutes les 0.7 s
            Timer arrivee = new Timer(700, e -> {
                try {
                    peage.ajouterVehicule(genererVehiculeAleatoire(random));
                    peage.notifierFileChangee();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            });
            arrivee.start();

            // Simule le traitement des véhicules toutes les 1.5 s
            Timer traitement = new Timer(1500, e -> {
                if (peage.getTailleFile() == 0) return;
                try {
                    Vehicule v = peage.retirerVehicule();
                    peage.encaisser(v);
                    int idGuichetSimule = 1 + random.nextInt(frame.getNombreGuichetsDemandes());
                    peage.notifierVehiculeTraite(v, idGuichetSimule);
                    peage.notifierFileChangee();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            });
            traitement.start();
        });
    }

    private static Vehicule genererVehiculeAleatoire(Random random) {
        String immatriculation = "CM-" + String.format("%04d", compteurImmatriculation++);
        int type = random.nextInt(3);
        return switch (type) {
            case 0 -> new Camion(immatriculation);
            case 1 -> new Bus(immatriculation);
            default -> new Berline(immatriculation);
        };
    }
}
