package ui;

import javax.swing.*;
import java.awt.*;

public class PanneauFile extends JPanel {

    private JProgressBar progressBar;
    private JLabel labelSolde;

    public PanneauFile() {
        // Organisation verticale simple
        setLayout(new GridLayout(2, 1, 10, 10));
        setBorder(BorderFactory.createTitledBorder("État de la File d'Attente"));

        //  Configuration de la barre de progression
        progressBar = new JProgressBar(0, 50);
        progressBar.setStringPainted(true);
        progressBar.setString("File vide (0 véhicule)");

        labelSolde = new JLabel("Solde actuel : 0 FCFA", SwingConstants.CENTER);
        labelSolde.setFont(new Font("Arial", Font.BOLD, 16));
        labelSolde.setForeground(new Color(34, 139, 34));

        // Ajout des composants dans le panneau
        add(progressBar);
        add(labelSolde);
    }

    //  Sécurisation avec invokeLater
    public void actualiserDonnees(int tailleFile, double soldeCaisse) {
        SwingUtilities.invokeLater(() -> {
            progressBar.setValue(tailleFile);
            progressBar.setString(tailleFile + " véhicule(s) en attente");
            labelSolde.setText(String.format("Solde actuel : %.0f FCFA", soldeCaisse));
        });
    }
}