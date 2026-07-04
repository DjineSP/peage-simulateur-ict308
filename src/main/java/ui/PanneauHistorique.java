package ui;

import core.Vehicule;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

// PanneauHistorique est une classe Java qui représente le panneau d'affichage de l'historique des passages de véhicules à l'interface utilisateur graphique (IHM) de l'application de péage. Elle hérite de JPanel et contient un JTable pour visualiser les informations sur les véhicules traités, telles que l'immatriculation, le type, le montant payé, le guichet utilisé, ainsi que les horaires d'arrivée et de passage.
public class PanneauHistorique extends JPanel {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final DefaultTableModel modele = new DefaultTableModel(
            new Object[]{"N°", "Immat.", "Type", "Montant", "Guichet", "Arrivée", "Passage", "Attente"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(modele);

    public PanneauHistorique() {
        setLayout(new BorderLayout(6, 6));
        setBackground(Color.WHITE);
        setBorder(new CompoundBorder(
                new LineBorder(new Color(0xC9C9C9)),
                new EmptyBorder(10, 10, 10, 10)));

        table.setRowHeight(22);
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer numeroRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                return super.getTableCellRendererComponent(t, row + 1,
                        isSelected, hasFocus, row, column);
            }
        };
        numeroRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(numeroRenderer);
        table.getColumnModel().getColumn(0).setMaxWidth(44);

        add(new JLabel("Passages enregistrés"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    // Ajoute un passage de véhicule à l'historique (le plus récent en haut).
    public void ajouterPassage(Vehicule v, int idGuichet, double montant) {
        LocalDateTime arrivee = Instant.ofEpochMilli(v.getDateArrivee())
                .atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime passage = LocalDateTime.now();
        SwingUtilities.invokeLater(() -> modele.insertRow(0,
                ligne(v.getImmatriculation(), v.getClass().getSimpleName(),
                        montant, idGuichet, arrivee, passage)));
    }

    // Ajoute une ligne d'historique relue en base (le plus récent en premier).
    public void ajouterLigneEnBas(String immat, String type, double montant, int idGuichet,
                                  LocalDateTime arrivee, LocalDateTime passage) {
        SwingUtilities.invokeLater(() ->
                modele.addRow(ligne(immat, type, montant, idGuichet, arrivee, passage)));
    }

    // Vide l'historique affiché (avant de recharger depuis la base).
    public void vider() {
        SwingUtilities.invokeLater(() -> modele.setRowCount(0));
    }

    private Object[] ligne(String immat, String type, double montant, int idGuichet,
                           LocalDateTime arrivee, LocalDateTime passage) {
        long attenteSec = Duration.between(arrivee, passage).getSeconds();
        return new Object[]{
                null,   // colonne N° : valeur ignoree, calculee par le renderer
                immat,
                type,
                String.format("%.0f", montant),
                idGuichet >= 0 ? String.valueOf(idGuichet) : "—",
                FMT.format(arrivee),
                FMT.format(passage),
                attenteSec + " s"
        };
    }
}
