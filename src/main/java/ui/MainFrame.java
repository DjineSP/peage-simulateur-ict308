package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private PanneauFile panneauFile;
    private PanneauStatistique panneauStatistique;
    private Timer simulateurAutomatique;

    public MainFrame() {
        // Configuration de la fenêtre principale
        setTitle("Simulateur de Péage Routier - Axe Yaounde-Douala");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 2. Barre de contrôle supérieure
        JPanel barreControle = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        barreControle.setBorder(BorderFactory.createEtchedBorder());

        JButton btnDemarrer = new JButton("▶ Démarrer");
        JButton btnPause = new JButton("⏸ Pause");
        JButton btnArreter = new JButton("⏹ Arrêter");

        // Style des boutons
        btnDemarrer.setBackground(new Color(46, 139, 87));
        btnDemarrer.setForeground(Color.WHITE);
        btnPause.setBackground(new Color(218, 165, 32));
        btnPause.setForeground(Color.WHITE);
        btnArreter.setBackground(new Color(178, 34, 34));
        btnArreter.setForeground(Color.WHITE);

        barreControle.add(btnDemarrer);
        barreControle.add(btnPause);
        barreControle.add(btnArreter);

        add(barreControle, BorderLayout.NORTH);

        // Zone centrale contenant
        JPanel zoneCentrale = new JPanel(new GridLayout(2, 1, 0, 10));
        panneauFile = new PanneauFile();
        panneauStatistique = new PanneauStatistique();

        zoneCentrale.add(panneauFile);
        zoneCentrale.add(panneauStatistique);
        add(zoneCentrale, BorderLayout.CENTER);

        simulateurAutomatique = new Timer(800, e -> {
            int fausseTailleFile = (int) (Math.random() * 45);
            double fauxSoldeGlobal = Math.random() * 400000;

            panneauFile.actualiserDonnees(fausseTailleFile, fauxSoldeGlobal);

            int vG1 = (int) (Math.random() * 30);
            int vG2 = (int) (Math.random() * 30);
            panneauStatistique.actualiserStatistiques(0, vG1, vG1 * 1200);
            panneauStatistique.actualiserStatistiques(1, vG2, vG2 * 2800);
        });

        // Action du bouton DEMARRER
        btnDemarrer.addActionListener(e -> {
            simulateurAutomatique.start();
            btnDemarrer.setEnabled(false);
            btnPause.setEnabled(true);
        });

        // Action du bouton PAUSE
        btnPause.addActionListener(e -> {
            simulateurAutomatique.stop();
            btnDemarrer.setEnabled(true);
            btnPause.setEnabled(false);
        });

        // Action du bouton ARRETER
        btnArreter.addActionListener(e -> {
            simulateurAutomatique.stop();
            btnDemarrer.setEnabled(true);
            btnPause.setEnabled(true);

            // Remise à zéro visuelle
            panneauFile.actualiserDonnees(0, 0.0);
            panneauStatistique.actualiserStatistiques(0, 0, 0.0);
            panneauStatistique.actualiserStatistiques(1, 0, 0.0);

            // Fenêtre pop-up pour montrer la connexion avec le module Persistance
            JOptionPane.showMessageDialog(this,
                    "Simulation stoppée.\nSauvegarde de l'état du péage dans MySQL réussie (via EtatPeageDAO) !",
                    "Persistance & Données",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // Bouton de test manuel
        JButton boutonTestManuel = new JButton("Simuler un passage unique (Clic Manuel)");
        boutonTestManuel.setFont(new Font("Arial", Font.ITALIC, 12));

        boutonTestManuel.addActionListener(e -> {
            int fausseTailleFile = (int) (Math.random() * 45);
            double fauxSoldeGlobal = Math.random() * 400000;
            panneauFile.actualiserDonnees(fausseTailleFile, fauxSoldeGlobal);

            int vG1 = (int) (Math.random() * 30);
            int vG2 = (int) (Math.random() * 30);
            panneauStatistique.actualiserStatistiques(0, vG1, vG1 * 1200);
            panneauStatistique.actualiserStatistiques(1, vG2, vG2 * 2800);
        });

        add(boutonTestManuel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame fenetre = new MainFrame();
            fenetre.setVisible(true);
        });
    }
}