package com.example.transportservice.DTO;

import java.time.LocalDate;

public class VoyageDTO {
    private Long id;
    private String titre;
    private String destination;
    private LocalDate dateDeDepart;
    private LocalDate dateRetour;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getDateDeDepart() {
        return dateDeDepart;
    }

    public void setDateDeDepart(LocalDate dateDeDepart) {
        this.dateDeDepart = dateDeDepart;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(LocalDate dateRetour) {
        this.dateRetour = dateRetour;
    }
}
