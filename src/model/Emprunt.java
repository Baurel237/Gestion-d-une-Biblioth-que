package model;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt {

    // Attributs
    private int idEmprunt;
    private int membreId;
    private int livreId;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;

    // Constructeur
    public Emprunt(int idEmprunt, int membreId, int livreId,
                   LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        this.idEmprunt = idEmprunt;
        this.membreId = membreId;
        this.livreId = livreId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    // Getters et Setters
    public int getIdEmprunt() {
        return idEmprunt;
    }

    public int getMembreId() {
        return membreId;
    }

    public int getLivreId() {
        return livreId;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public LocalDate getDateRetourEffective() {
        return dateRetourEffective;
    }

    public void setDateRetourEffective(LocalDate dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }

    // Calcul de pénalité
    public int calculerPenalite() {
        if (dateRetourEffective == null || !dateRetourEffective.isAfter(dateRetourPrevue)) {
            return 0;
        }

        long joursRetard = ChronoUnit.DAYS.between(dateRetourPrevue, dateRetourEffective);
        return (int) joursRetard * 100; // 100 F CFA / jour
    }
}
