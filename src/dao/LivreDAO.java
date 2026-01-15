package dao;

import model.Livre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDAO {

    // 1. Ajouter un nouveau livre [cite: 13, 101]
    public void ajouterLivre(Livre livre) {
        String sql = "INSERT INTO livres (titre, auteur, categorie, nombre_exemplaires) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, livre.getTitre());
            pstmt.setString(2, livre.getAuteur());
            pstmt.setString(3, livre.getCategorie());
            pstmt.setInt(4, livre.getNombreExemplaires());

            pstmt.executeUpdate();
            System.out.println("Livre enregistré en base de données !");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du livre : " + e.getMessage());
        }
    }

    // 2. Rechercher par titre ou catégorie [cite: 14, 29, 32]
    public List<Livre> rechercherLivres(String critere, String valeur) {
        List<Livre> resultats = new ArrayList<>();
        // On utilise "LIKE" pour permettre des recherches partielles
        String sql = "SELECT * FROM livres WHERE " + critere + " ILIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + valeur + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Livre livre = new Livre(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getString("categorie"),
                        rs.getInt("nombre_exemplaires")
                );
                resultats.add(livre);
            }
        } catch (SQLException e) {
            System.err.println("Erreur de recherche : " + e.getMessage());
        }
        return resultats;
    }

    // 3. Afficher tous les livres [cite: 15]
    public List<Livre> listerTous() {
        List<Livre> liste = new ArrayList<>();
        String sql = "SELECT * FROM livres";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                liste.add(new Livre(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getString("categorie"),
                        rs.getInt("nombre_exemplaires")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erreur de liste : " + e.getMessage());
        }
        return liste;
    }
}