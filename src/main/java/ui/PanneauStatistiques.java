package ui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.Locale;

// PanneauStatistiques est une classe Java qui représente le panneau d'affichage des statistiques de l'interface utilisateur graphique (IHM) de l'application de péage. Elle hérite de JPanel et contient des JLabel pour afficher le nombre de véhicules traités, le solde de la caisse et le temps d'attente moyen.
public class PanneauStatistiques extends JPanel {

    private final JLabel labelVehicules = new JLabel();
    private final JLabel labelSolde = new JLabel();
    private final JLabel labelAttente = new JLabel();

    private final NumberFormat formatMontant = NumberFormat.getNumberInstance(Locale.FRANCE);

    public PanneauStatistiques() {
        setLayout(new GridLayout(1, 3, 10, 0));
        setBorder(new EmptyBorder(10, 10, 5, 10));

        add(creerCarte("Véhicules traités", labelVehicules));
        add(creerCarte("Solde caisse", labelSolde));
        add(creerCarte("Attente moyenne", labelAttente));

        setVehiculesTraites(0);
        setSoldeCaisse(0);
        setAttenteMoyenne(0);
    }

    private JPanel creerCarte(String titre, JLabel valeur) {
        JPanel carte = new JPanel(new BorderLayout(4, 4));
        carte.setBackground(Color.WHITE);
        carte.setBorder(new CompoundBorder(
                new LineBorder(new Color(0xC9C9C9)),
                new EmptyBorder(8, 10, 8, 10)));

        JLabel labelTitre = new JLabel(titre);
        labelTitre.setForeground(new Color(0x6A6A6A));
        labelTitre.setFont(labelTitre.getFont().deriveFont(11f));

        valeur.setFont(valeur.getFont().deriveFont(Font.PLAIN, 18f));

        carte.add(labelTitre, BorderLayout.NORTH);
        carte.add(valeur, BorderLayout.CENTER);
        return carte;
    }

    public void setVehiculesTraites(int total) {
        labelVehicules.setText(String.valueOf(total));
    }

    public void setSoldeCaisse(double solde) {
        labelSolde.setText(formatMontant.format(solde) + " FCFA");
    }

    public void setAttenteMoyenne(double secondes) {
        labelAttente.setText(String.format("%.0f s", secondes));
    }
}
