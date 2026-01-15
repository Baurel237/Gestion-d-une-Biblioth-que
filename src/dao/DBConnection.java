package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Modifiez ces informations selon votre configuration locale
    private static final String URL = "jdbc:postgresql://localhost:5432/bibliotheque_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "VOTRE_MOT_DE_PASSE";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion à la base de données réussie !");
        } catch (SQLException e) {
            System.err.println("Erreur de connexion : " + e.getMessage());
        }
        return connection;
    }
}