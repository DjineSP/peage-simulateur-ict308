package ui;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

// PanneauCommandes est une classe Java qui représente le panneau de commandes de l'interface utilisateur graphique (IHM) de l'application de péage. Elle hérite de JPanel et contient des composants pour configurer le nombre de guichets, la capacité de la file d'attente, ainsi que des boutons pour démarrer, arrêter et réinitialiser la simulation.
public class PanneauCommandes extends JPanel {

    private final JSpinner spinnerGuichets = new JSpinner(new SpinnerNumberModel(3, 1, 6, 1));
    private final JSpinner spinnerCapacite = new JSpinner(new SpinnerNumberModel(20, 1, 100, 1));
    private final JButton btnDemarrer = new JButton("Démarrer");
    private final JButton btnArreter = new JButton("Arrêter");
    private final JButton btnReset = new JButton("Reset");

    public PanneauCommandes() {
        setLayout(new BorderLayout(10, 0));
        setBackground(Color.WHITE);
        setBorder(new CompoundBorder(
                new LineBorder(new Color(0xC9C9C9)),
                new EmptyBorder(6, 10, 6, 10)));

        btnArreter.setEnabled(false);

        // Groupe de gauche : reglages + demarrer / arreter.
        JPanel gauche = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        gauche.setOpaque(false);
        gauche.add(new JLabel("Nombre de guichets"));
        gauche.add(spinnerGuichets);
        gauche.add(new JLabel("Capacité file"));
        gauche.add(spinnerCapacite);
        gauche.add(btnDemarrer);
        gauche.add(btnArreter);

        // Reset : rouge et isole a l'extreme droite (action destructrice).
        btnReset.setBackground(new Color(0xC0392B));
        btnReset.setForeground(Color.WHITE);
        btnReset.setOpaque(true);
        btnReset.setBorderPainted(false);

        JPanel droite = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        droite.setOpaque(false);
        droite.add(btnReset);

        add(gauche, BorderLayout.CENTER);
        add(droite, BorderLayout.EAST);
    }

    public int getNombreGuichets() {
        return (Integer) spinnerGuichets.getValue();
    }

    public int getCapaciteFile() {
        return (Integer) spinnerCapacite.getValue();
    }

    public void setOnDemarrer(Runnable action) {
        btnDemarrer.addActionListener(e -> {
            action.run();
            btnDemarrer.setEnabled(false);
            btnArreter.setEnabled(true);
            spinnerGuichets.setEnabled(false);
            spinnerCapacite.setEnabled(false);
            // Reset interdit pendant que les threads tournent.
            btnReset.setEnabled(false);
        });
    }

    public void setOnArreter(Runnable action) {
        btnArreter.addActionListener(e -> {
            action.run();
            btnDemarrer.setEnabled(true);
            btnArreter.setEnabled(false);
            spinnerGuichets.setEnabled(true);
            spinnerCapacite.setEnabled(true);
            btnReset.setEnabled(true);
        });
    }

    public void setOnReset(Runnable action) {
        btnReset.addActionListener(e -> {
            int choix = JOptionPane.showConfirmDialog(
                    SwingUtilities.getWindowAncestor(this),
                    "Vider TOUT l'historique (base de données + affichage)\n"
                            + "et repartir de zéro ?\n\nCette action est irréversible.",
                    "Confirmer le Reset",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (choix == JOptionPane.YES_OPTION) {
                action.run();
            }
        });
    }
}
