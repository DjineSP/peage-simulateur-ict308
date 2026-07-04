package ui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.BorderLayout;
import java.awt.Color;

// PanneauFile est une classe Java qui représente le panneau d'affichage de la file d'attente de l'interface utilisateur graphique (IHM) de l'application de péage. Elle hérite de JPanel et contient un JLabel pour le titre et un JProgressBar pour visualiser la taille actuelle de la file d'attente par rapport à sa capacité maximale.
public class PanneauFile extends JPanel {

    private static final int CAPACITE_PAR_DEFAUT = 20;

    private int capacite = CAPACITE_PAR_DEFAUT;

    private final JLabel labelTitre = new JLabel();
    private final JProgressBar progressBar = new JProgressBar(0, CAPACITE_PAR_DEFAUT);

    public PanneauFile() {
        setLayout(new BorderLayout(6, 6));
        setBackground(Color.WHITE);
        setBorder(new CompoundBorder(
                new LineBorder(new Color(0xC9C9C9)),
                new EmptyBorder(10, 10, 10, 10)));

        add(labelTitre, BorderLayout.NORTH);
        add(progressBar, BorderLayout.CENTER);

        setTailleFile(0);
    }

    // Met à jour la capacité maximale de la file (appelé par l'IHM).
    public void setCapacite(int capacite) {
        SwingUtilities.invokeLater(() -> {
            this.capacite = capacite;
            progressBar.setMaximum(capacite);
        });
    }

    public void setTailleFile(int tailleFile) {
        SwingUtilities.invokeLater(() -> {
            int valeur = Math.min(tailleFile, capacite);
            progressBar.setValue(valeur);
            labelTitre.setText("File d'attente au péage - " + tailleFile + " véhicule(s) en attente");
        });
    }
}
