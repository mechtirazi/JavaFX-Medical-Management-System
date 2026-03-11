package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connexion {
    private static final String URL = "jdbc:mysql://localhost:3306/hopital";
    private static final String USER = "admin";      // identifiant personnalisé
    private static final String PASSWORD = "admin";  // mot de passe correspondant

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
