package com.example.avisservice.DTO;

import java.time.LocalDate;

public class VoyageDTO {
    private Long id;
    private String titre;
    private String description;
    private String destination;
    private Double prix;
    private Integer placesDisponibles;
    private String typeVoyage;  // si c’est un enum côté service, ici on met en String pour la simplicité
    private LocalDate dateDeDepart;
    private LocalDate dateRetour;

    // Getters et Setters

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

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Double getPrix() {
        return prix;
    }
    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Integer getPlacesDisponibles() {
        return placesDisponibles;
    }
    public void setPlacesDisponibles(Integer placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }

    public String getTypeVoyage() {
        return typeVoyage;
    }
    public void setTypeVoyage(String typeVoyage) {
        this.typeVoyage = typeVoyage;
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
