package persistence;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EtatPeageDAOJdbc implements EtatPeageDAO {

    @Override
    public void sauvegarder(EtatPeage etat) {
        String sql = "INSERT INTO etat_peage (axe, solde_caisse, total_vehicules_traites, date_sauvegarde) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection cnx = ConnexionMySQL.ouvrir();
             PreparedStatement stmt = cnx.prepareStatement(sql)) {
            stmt.setString(1, etat.axe());
            stmt.setDouble(2, etat.soldeCaisse());
            stmt.setLong(3, etat.totalVehiculesTraites());
            stmt.setTimestamp(4, Timestamp.valueOf(etat.dateSauvegarde()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Échec de la sauvegarde de l'état du péage", e);
        }
    }

    @Override
    public List<EtatPeage> listerTout() {
        String sql = "SELECT id, axe, solde_caisse, total_vehicules_traites, date_sauvegarde "
                + "FROM etat_peage ORDER BY date_sauvegarde";
        List<EtatPeage> resultats = new ArrayList<>();
        try (Connection cnx = ConnexionMySQL.ouvrir();
             Statement stmt = cnx.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                resultats.add(mapper(rs));
            }
        } catch (SQLException e) {
            throw new PersistenceException("Échec de la lecture des états du péage", e);
        }
        return resultats;
    }

    @Override
    public Optional<EtatPeage> dernierPourAxe(String axe) {
        String sql = "SELECT id, axe, solde_caisse, total_vehicules_traites, date_sauvegarde "
                + "FROM etat_peage WHERE axe = ? ORDER BY date_sauvegarde DESC LIMIT 1";
        try (Connection cnx = ConnexionMySQL.ouvrir();
             PreparedStatement stmt = cnx.prepareStatement(sql)) {
            stmt.setString(1, axe);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapper(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new PersistenceException("Échec de la lecture du dernier état pour l'axe " + axe, e);
        }
    }

    private EtatPeage mapper(ResultSet rs) throws SQLException {
        return new EtatPeage(
                rs.getLong("id"),
                rs.getString("axe"),
                rs.getDouble("solde_caisse"),
                rs.getLong("total_vehicules_traites"),
                rs.getTimestamp("date_sauvegarde").toLocalDateTime()
        );
    }
}
