import concurrency.SimulateurPeage;
import core.Peage;
import persistence.PassageDAO;
import persistence.PassageEnregistre;
import persistence.StatistiquesSession;
import ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Peage peage = new Peage();
        PassageDAO passageDAO = new PassageDAO();
        SimulateurPeage simulateur = new SimulateurPeage(peage, passageDAO);

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(peage);
            peage.addListener(frame);

            frame.setOnDemarrer(() -> {
                int capacite = frame.getCapaciteFileDemandee();
                peage.setCapaciteMax(capacite);   // borne la file (tampon borne)
                frame.setCapaciteFile(capacite);  // aligne l'affichage
                simulateur.demarrer(frame.getNombreGuichetsDemandes());
            });
            frame.setOnArreter(simulateur::arreter);

            // Reset : vide la base ET l'etat en memoire ET l'affichage.
            frame.setOnReset(() -> {
                passageDAO.viderHistorique();
                peage.reinitialiser();
                frame.reinitialiserAffichage();
            });

            // Charger depuis la base : relit les statistiques et l'historique, met a jour l'IHM.
            Runnable chargerDepuisBase = () -> {
                StatistiquesSession stats = passageDAO.getStatistiques();
                peage.charger(stats.solde(), stats.total(), stats.attenteMoyenneSecondes());
                frame.afficherStatistiques(stats.total(), stats.solde(),
                        stats.attenteMoyenneSecondes());
                frame.viderHistorique();
                for (PassageEnregistre p : passageDAO.getTousLesPassages()) {
                    frame.ajouterLigneHistorique(p.immatriculation(), p.typeVehicule(),
                            p.montant(), p.idGuichet(), p.dateArrivee(), p.datePassage());
                }
            };

            frame.setVisible(true);

            // Chargement AUTOMATIQUE au demarrage.
            chargerDepuisBase.run();
        });
    }
}
