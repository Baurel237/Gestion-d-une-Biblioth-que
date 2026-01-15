package dao;

import model.Emprunt;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {

    // 1. Enregistrer un emprunt [cite: 25]
    public void enregistrerEmprunt(Emprunt emprunt) {
        String sql = "INSERT INTO emprunts (membre_id, livre_id, date_emprunt, date_retour_prevue) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, emprunt.getMembreId());
            pstmt.setInt(2, emprunt.getLivreId());
            pstmt.setDate(3, Date.valueOf(emprunt.getDateEmprunt()));
            pstmt.setDate(4, Date.valueOf(emprunt.getDateRetourPrevue()));

            pstmt.executeUpdate();

            // Mise à jour du stock de livres : -1 exemplaire
            updateStockLivre(emprunt.getLivreId(), -1);

            System.out.println("Emprunt enregistré avec succès !");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'emprunt : " + e.getMessage());
        }
    }

    // 2. Gérer le retour d'un livre et calcul des pénalités [cite: 26, 27]
    public void retournerLivre(int idEmprunt) {
        String sqlSelect = "SELECT livre_id, date_retour_prevue FROM emprunts WHERE id_emprunt = ?";
        String sqlUpdate = "UPDATE emprunts SET date_retour_effective = ? WHERE id_emprunt = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmtSelect = conn.prepareStatement(sqlSelect);
             PreparedStatement pstmtUpdate = conn.prepareStatement(sqlUpdate)) {

            // Récupérer les infos pour le stock et le calcul du retard
            pstmtSelect.setInt(1, idEmprunt);
            ResultSet rs = pstmtSelect.executeQuery();

            if (rs.next()) {
                int livreId = rs.getInt("livre_id");
                LocalDate datePrevue = rs.getDate("date_retour_prevue").toLocalDate();
                LocalDate dateEffective = LocalDate.now();

                // Mettre à jour la date de retour effective
                pstmtUpdate.setDate(1, Date.valueOf(dateEffective));
                pstmtUpdate.setInt(2, idEmprunt);
                pstmtUpdate.executeUpdate();

                // Remettre le livre en stock : +1 exemplaire
                updateStockLivre(livreId, 1);

                System.out.println("Livre retourné !");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du retour : " + e.getMessage());
        }
    }

    // Méthode utilitaire pour modifier le nombre d'exemplaires
    private void updateStockLivre(int livreId, int changement) throws SQLException {
        String sql = "UPDATE livres SET nombre_exemplaires = nombre_exemplaires + ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, changement);
            pstmt.setInt(2, livreId);
            pstmt.executeUpdate();
        }
    }
}