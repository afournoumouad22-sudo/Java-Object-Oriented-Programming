package banque.config;

import banque.exceptions.BDException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnexionBD {
    private static Connection connexion;

    private ConnexionBD() {
    }


    public static Connection getConnexion() {
        try {
            if (connexion == null || connexion.isClosed()) {
                Properties p = new Properties();
                try (InputStream in = ConnexionBD.class.getResourceAsStream("/app.properties")) {
                    p.load(in);
                }
                connexion = DriverManager.getConnection(
                        p.getProperty("url"),
                        p.getProperty("username"),
                        p.getProperty("password", ""));
            }
            return connexion;
        } catch (SQLException | IOException e) {
            throw new BDException("Connexion à la base impossible", e);
        }
    }

   
    public static void rollback() {
        try {
            getConnexion().rollback();
        } catch (SQLException e) {
            throw new BDException("Erreur lors du rollback", e);
        }
    }

    
    public static void commit(ActionBD action) {
        Connection c = getConnexion();
        try {
            if (!c.getAutoCommit()) {   
                action.executer();
                return;
            }
            c.setAutoCommit(false);
            try {
                action.executer();
                c.commit();
            } catch (SQLException | RuntimeException e) {
                rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new BDException("Erreur de transaction : " + e.getMessage(), e);
        }
    }

    public static void fermer() {
        try {
            if (connexion != null && !connexion.isClosed()) connexion.close();
        } catch (SQLException e) {
            throw new BDException("Erreur a la fermeture", e);
        }
    }
}
