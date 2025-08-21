package com.example.voyageservice.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Base64;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voyage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private String destination;

    private LocalDate dateDeDepart;
    private LocalDate dateRetour;

    private Double prix;
    private Integer placesDisponibles;

    @Enumerated(EnumType.STRING)
    private TypeVoyage typeVoyage;

    @Lob
    private byte[] image;

    // Setter pour Base64 (pour JSON)
    public void setImage(String base64) {
        if (base64 != null && !base64.isEmpty()) {
            this.image = Base64.getDecoder().decode(base64);
        }
    }

    // Nouveau setter pour BLOB direct
    public void setImage(byte[] image) {
        this.image = image;
    }

    // Getter en Base64 (pour JSON)
    public String getImage() {
        if (this.image != null && this.image.length > 0) {
            return Base64.getEncoder().encodeToString(this.image);
        }
        return null;
    }


    public enum TypeVoyage {
        CIRCUIT, SEJOUR, EXCURSION
    }
}
