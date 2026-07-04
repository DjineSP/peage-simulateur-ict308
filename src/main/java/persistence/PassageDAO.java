package persistence;

import core.Vehicule;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class PassageDAO {

    public void enregistrerPassage(Vehicule v, int idGuichet, double montant) {
        String sql = "INSERT INTO historique_passages "
                + "(immatriculation, type_vehicule, montant, id_guichet, date_arrivee, date_passage) "
                + "VALUES (?,?,?,?,?,?)";
        try (Connection conn = ConnexionDB.getConnexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getImmatriculation());
            ps.setString(2, v.getClass().getSimpleName());
            ps.setDouble(3, montant);
            ps.setInt(4, idGuichet);
            ps.setTimestamp(5, new Timestamp(v.getDateArrivee()));
            ps.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Erreur enregistrement passage : " + ex.getMessage());
        }
    }

    // Vider l'historique des passages (appelé par l'IHM lors d'un reset)
    public void viderHistorique() {
        try (Connection conn = ConnexionDB.getConnexion();
             Statement st = conn.createStatement()) {
            st.executeUpdate("DELETE FROM historique_passages");
        } catch (SQLException ex) {
            System.err.println("Erreur vidage historique : " + ex.getMessage());
        }
    }

    // Retourne les statistiques globales de la session (appelé par l'IHM lors d'un chargement)
    public StatistiquesSession getStatistiques() {
        String sql = "SELECT COUNT(*) AS total, "
                + "COALESCE(SUM(montant), 0) AS solde, "
                + "COALESCE(AVG(TIMESTAMPDIFF(SECOND, date_arrivee, date_passage)), 0) AS attente "
                + "FROM historique_passages";
        try (Connection conn = ConnexionDB.getConnexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return new StatistiquesSession(
                        rs.getLong("total"),
                        rs.getDouble("solde"),
                        rs.getDouble("attente"));
            }
        } catch (SQLException ex) {
            System.err.println("Erreur lecture statistiques : " + ex.getMessage());
        }
        return new StatistiquesSession(0, 0, 0);
    }

    // Retourne tous les passages enregistrés (appelé par l'IHM lors d'un chargement)
    public List<PassageEnregistre> getTousLesPassages() {
        String sql = "SELECT immatriculation, type_vehicule, montant, id_guichet, "
                + "date_arrivee, date_passage FROM historique_passages "
                + "ORDER BY date_passage DESC";
        List<PassageEnregistre> resultats = new ArrayList<>();
        try (Connection conn = ConnexionDB.getConnexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                resultats.add(new PassageEnregistre(
                        rs.getString("immatriculation"),
                        rs.getString("type_vehicule"),
                        rs.getDouble("montant"),
                        rs.getInt("id_guichet"),
                        rs.getTimestamp("date_arrivee").toLocalDateTime(),
                        rs.getTimestamp("date_passage").toLocalDateTime()));
            }
        } catch (SQLException ex) {
            System.err.println("Erreur lecture des passages : " + ex.getMessage());
        }
        return resultats;
    }
}
