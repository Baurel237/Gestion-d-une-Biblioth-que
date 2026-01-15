package dao;

import model.Membre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MembreDAO {

    // 1. Inscrire un nouveau membre [cite: 18]
    public void inscrireMembre(Membre membre) {
        String sql = "INSERT INTO membres (nom, prenom, email, date_adhesion) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, membre.getNom());
            pstmt.setString(2, membre.getPrenom());
            pstmt.setString(3, membre.getEmail());
            pstmt.setDate(4, Date.valueOf(membre.getDateAdhesion()));

            pstmt.executeUpdate();
            System.out.println("Membre inscrit avec succès dans la base de données !");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'inscription : " + e.getMessage());
        }
    }

    // 2. Rechercher un membre par nom [cite: 20]
    public List<Membre> rechercherParNom(String nom) {
        List<Membre> membres = new ArrayList<>();
        String sql = "SELECT * FROM membres WHERE nom ILIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + nom + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                membres.add(new Membre(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getDate("date_adhesion").toLocalDate()
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erreur de recherche membre : " + e.getMessage());
        }
        return membres;
    }

    // 3. Supprimer un membre [cite: 19]
    public void supprimerMembre(int id) {
        String sql = "DELETE FROM membres WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Le membre avec l'ID " + id + " a été supprimé.");
            } else {
                System.out.println("Aucun membre trouvé avec cet ID.");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }
}