package persistence;

import java.sql.*;

public class ConnexionDB {
    private static final String URL = "jdbc:mariadb://localhost:3306/peage_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void testerConnexion() {
        try (Connection conn = getConnexion()) {
            System.out.println("Connexion MariaDB reussie : " + conn.getCatalog());
        } catch (SQLException e) {
            System.err.println("Echec de connexion MariaDB : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        testerConnexion();
    }
}
