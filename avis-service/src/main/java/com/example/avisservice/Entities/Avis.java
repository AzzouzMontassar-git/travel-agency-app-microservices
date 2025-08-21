package com.example.avisservice.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clientId; // id de l'utilisateur qui a donné l'avis
    private Long voyageId;

    @Enumerated(EnumType.STRING)
    private Note note;

    private String commentaire;

    private LocalDate dateAvis;

    public enum Note {
        UNE_STAR, DEUX_ETOILES, TROIS_ETOILES, QUATRE_ETOILES, CINQ_ETOILES
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(Long voyageId) {
        this.voyageId = voyageId;
    }

    public Note getNote() {
        return note;
    }

    public void setNote(Note note) {
        this.note = note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDate getDateAvis() {
        return dateAvis;
    }

    public void setDateAvis(LocalDate dateAvis) {
        this.dateAvis = dateAvis;
    }

    // Getters et Setters
    // ...
}
