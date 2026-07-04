package ui;

import core.FileAttenteListener;
import core.Peage;
import core.Vehicule;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;

// MainFrame est la classe principale de l'interface utilisateur graphique (IHM) de l'application de péage. Elle hérite de JFrame et implémente l'interface FileAttenteListener pour recevoir des notifications sur les changements dans la file d'attente et le traitement des véhicules.
public class MainFrame extends JFrame implements FileAttenteListener {

    private final PanneauStatistiques panneauStatistiques = new PanneauStatistiques();
    private final PanneauFile panneauFile = new PanneauFile();
    private final PanneauHistorique panneauHistorique = new PanneauHistorique();
    private final PanneauCommandes panneauCommandes = new PanneauCommandes();

    private final Peage peage;

    public MainFrame(Peage peage) {
        super("Simulateur de Péage - Axe Yaoundé-Douala");
        this.peage = peage;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 560);
        setLocationRelativeTo(null);

        JPanel centre = new JPanel(new GridLayout(2, 1, 0, 10));
        centre.add(panneauFile);
        centre.add(panneauHistorique);

        setLayout(new BorderLayout(10, 10));
        add(panneauStatistiques, BorderLayout.NORTH);
        add(centre, BorderLayout.CENTER);
        add(panneauCommandes, BorderLayout.SOUTH);
    }

    // Branche l'action du bouton Demarrer (fournie par Main a l'integration).
    public void setOnDemarrer(Runnable action) {
        panneauCommandes.setOnDemarrer(action);
    }

    // Branche l'action du bouton Arreter (fournie par Main a l'integration).
    public void setOnArreter(Runnable action) {
        panneauCommandes.setOnArreter(action);
    }

    // Branche l'action du bouton Reset (fournie par Main).
    public void setOnReset(Runnable action) {
        panneauCommandes.setOnReset(action);
    }

    // Remet toute l'IHM a zero (apres un Reset).
    public void reinitialiserAffichage() {
        panneauFile.setTailleFile(0);
        panneauStatistiques.setVehiculesTraites(0);
        panneauStatistiques.setSoldeCaisse(0);
        panneauStatistiques.setAttenteMoyenne(0);
        panneauHistorique.vider();
    }

    // Affiche des statistiques relues en base (chargement automatique).
    public void afficherStatistiques(long total, double solde, double attenteSecondes) {
        panneauStatistiques.setVehiculesTraites((int) total);
        panneauStatistiques.setSoldeCaisse(solde);
        panneauStatistiques.setAttenteMoyenne(attenteSecondes);
    }

    // Vide l'historique affiche (avant de recharger depuis la base).
    public void viderHistorique() {
        panneauHistorique.vider();
    }

    // Ajoute une ligne d'historique relue en base (le plus recent en premier).
    public void ajouterLigneHistorique(String immat, String type, double montant,
                                       int idGuichet, LocalDateTime dateArrivee,
                                       LocalDateTime datePassage) {
        panneauHistorique.ajouterLigneEnBas(immat, type, montant, idGuichet,
                dateArrivee, datePassage);
    }

    public int getNombreGuichetsDemandes() {
        return panneauCommandes.getNombreGuichets();
    }

    public int getCapaciteFileDemandee() {
        return panneauCommandes.getCapaciteFile();
    }

    /** Aligne la barre de progression de la file sur la capacite choisie. */
    public void setCapaciteFile(int capacite) {
        panneauFile.setCapacite(capacite);
    }

    @Override
    public void onFileChanged(int tailleFile, double soldeCaisse) {
        panneauFile.setTailleFile(tailleFile);
        panneauStatistiques.setSoldeCaisse(soldeCaisse);
    }

    @Override
    public void onVehiculeTraite(Vehicule v, int idGuichet) {
        panneauStatistiques.setVehiculesTraites((int) peage.getTotalVehiculesTraites());
        panneauStatistiques.setAttenteMoyenne(peage.getAttenteMoyenneSecondes());
        panneauHistorique.ajouterPassage(v, idGuichet, v.calculerTarif());
    }
}