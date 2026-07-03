package persistence;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConnexionMySQL {

    private static final Properties CONFIG = chargerConfig();

    private ConnexionMySQL() {
    }

    private static Properties chargerConfig() {
        Properties props = new Properties();
        try (InputStream in = ConnexionMySQL.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException("db.properties introuvable dans les resources");
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de charger db.properties", e);
        }
        return props;
    }

    public static Connection ouvrir() throws SQLException {
        String url = CONFIG.getProperty("db.url");
        String utilisateur = CONFIG.getProperty("db.user");
        String motDePasse = CONFIG.getProperty("db.password");
        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }
}
