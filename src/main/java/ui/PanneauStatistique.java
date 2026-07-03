package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanneauStatistique extends JPanel {

    private JTable tableauStats;
    private DefaultTableModel modeleTableau;

    public PanneauStatistique() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Rapports & Statistiques des Guichets"));

        // Définition des colonnes du tableau
        String[] colonnes = {"Type de Guichet", "Véhicules Traités", "Recettes (FCFA)"};

        modeleTableau = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableauStats = new JTable(modeleTableau);
        JScrollPane scrollPane = new JScrollPane(tableauStats);
        add(scrollPane, BorderLayout.CENTER);

        modeleTableau.addRow(new Object[]{"Guichet Automatique (A)", "0", "0 FCFA"});
        modeleTableau.addRow(new Object[]{"Guichet Manuel (B)", "0", "0 FCFA"});
    }

    // Méthode de mise à jour sécurisée pour les statistiques
    public void actualiserStatistiques(int ligne, int vehicules, double totalPercu) {
        SwingUtilities.invokeLater(() -> {
            if (ligne < modeleTableau.getRowCount()) {
                modeleTableau.setValueAt(String.valueOf(vehicules), ligne, 1);
                modeleTableau.setValueAt(String.format("%.0f FCFA", totalPercu), ligne, 2);
            }
        });
    }
}