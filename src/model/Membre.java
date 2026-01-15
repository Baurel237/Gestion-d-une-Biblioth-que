package model;

import java.time.LocalDate;

public class Membre {

    // Attributs
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private LocalDate dateAdhesion;

    // Constructeur
    public Membre(int id, String nom, String prenom, String email, LocalDate dateAdhesion) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateAdhesion = dateAdhesion;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(LocalDate dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    // Méthode métier
    public void afficherDetails() {
        System.out.println("Membre [ID=" + id +
                ", Nom=" + nom +
                ", Prénom=" + prenom +
                ", Email=" + email +
                ", Date d'adhésion=" + dateAdhesion + "]");
    }
}
