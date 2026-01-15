import Services.BibliothequeService;
import model.Livre;
import model.Membre;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliothequeService service = new BibliothequeService();
        Scanner scanner = new Scanner(System.in);
        int choix;

        System.out.println("=== SYSTÈME DE GESTION DE BIBLIOTHÈQUE ===");

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Ajouter un Livre");
            System.out.println("2. Afficher tous les Livres");
            System.out.println("3. Rechercher un Livre (Titre)");
            System.out.println("4. Inscrire un Membre");
            System.out.println("5. Enregistrer un Emprunt");
            System.out.println("6. Retourner un Livre");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer le retour à la ligne

            switch (choix) {
                case 1:
                    System.out.print("Titre : "); String titre = scanner.nextLine();
                    System.out.print("Auteur : "); String auteur = scanner.nextLine();
                    System.out.print("Catégorie : "); String cat = scanner.nextLine();
                    System.out.print("Nombre d'exemplaires : "); int nbr = scanner.nextInt();
                    service.ajouterLivre(new Livre(0, titre, auteur, cat, nbr));
                    break;

                case 2:
                    service.afficherLivres();
                    break;

                case 3:
                    System.out.print("Entrez le titre à rechercher : ");
                    String titreRech = scanner.nextLine();
                    service.rechercherLivreParTitre(titreRech);
                    break;

                case 4:
                    System.out.print("Nom : "); String nom = scanner.nextLine();
                    System.out.print("Prénom : "); String prenom = scanner.nextLine();
                    System.out.print("Email : "); String email = scanner.nextLine();
                    service.ajouterMembre(new Membre(0, nom, prenom, email, LocalDate.now()));
                    break;

                case 5:
                    System.out.print("ID du Membre : "); int mId = scanner.nextInt();
                    System.out.print("ID du Livre : "); int lId = scanner.nextInt();
                    service.enregistrerEmprunt(mId, lId);
                    break;

                case 6:
                    System.out.print("ID de l'Emprunt à clôturer : ");
                    int eId = scanner.nextInt();
                    service.retournerLivre(eId);
                    break;

                case 0:
                    System.out.println("Fermeture de l'application...");
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        scanner.close();
    }
}