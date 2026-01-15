package Services;

import model.Emprunt;
import model.Livre;
import model.Membre;
import dao.EmpruntDAO;
import dao.LivreDAO;
import dao.MembreDAO;

import java.time.LocalDate;
import java.util.List;

public class BibliothequeService {

    // On initialise les DAO pour interagir avec PostgreSQL
    private LivreDAO livreDAO = new LivreDAO();
    private MembreDAO membreDAO = new MembreDAO();
    private EmpruntDAO empruntDAO = new EmpruntDAO();

    /* =========================
       GESTION DES LIVRES
       ========================= */

    public void ajouterLivre(Livre livre) {
        // Sauvegarde dans la base de données via le DAO
        livreDAO.ajouterLivre(livre);
        System.out.println("Livre ajouté avec succès dans la base.");
    }

    public void rechercherLivreParTitre(String titre) {
        // Utilise la recherche SQL du DAO
        List<Livre> resultats = livreDAO.rechercherLivres("titre", titre);
        if (resultats.isEmpty()) {
            System.out.println("Aucun livre trouvé avec ce titre.");
        } else {
            for (Livre l : resultats) {
                l.afficherDetails();
            }
        }
    }

    public void afficherLivres() {
        List<Livre> touslesLivres = livreDAO.listerTous();
        if (touslesLivres.isEmpty()) {
            System.out.println("Aucun livre disponible dans la base.");
            return;
        }
        for (Livre livre : touslesLivres) {
            livre.afficherDetails();
        }
    }

    /* =========================
       GESTION DES MEMBRES
       ========================= */

    public void ajouterMembre(Membre membre) {
        membreDAO.inscrireMembre(membre);
        System.out.println("Membre inscrit avec succès dans la base.");
    }

    public void rechercherMembreParNom(String nom) {
        List<Membre> membres = membreDAO.rechercherParNom(nom);
        if (membres.isEmpty()) {
            System.out.println("Aucun membre trouvé.");
        } else {
            for (Membre m : membres) {
                m.afficherDetails();
            }
        }
    }

    public void supprimerMembre(int id) {
        membreDAO.supprimerMembre(id);
    }

    /* =========================
       GESTION DES EMPRUNTS
       ========================= */

    public void enregistrerEmprunt(int membreId, int livreId) {
        // On crée l'objet Emprunt (l'ID 0 sera remplacé par le SERIAL de Postgres)
        Emprunt emprunt = new Emprunt(
                0,
                membreId,
                livreId,
                LocalDate.now(),
                LocalDate.now().plusDays(7)
        );

        empruntDAO.enregistrerEmprunt(emprunt);
        // Note: La mise à jour du stock (-1 livre) est déjà gérée dans EmpruntDAO
    }

    public void retournerLivre(int idEmprunt) {
        empruntDAO.retournerLivre(idEmprunt);
        // Le DAO s'occupe de mettre la date de retour et de rendre le livre disponible (+1)
    }
}