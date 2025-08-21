package com.example.avisservice.controller;

import com.example.avisservice.Entities.Avis;
import com.example.avisservice.DTO.UtilisateurDTO;
import com.example.avisservice.DTO.VoyageDTO;
import com.example.avisservice.service.AvisService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/avis")
public class AvisController {

    private final AvisService service;

    public AvisController(AvisService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Avis>> getAll() {
        List<Avis> avisList = service.getAll();
        if (avisList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(avisList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Avis> getById(@PathVariable Long id) {
        try {
            Avis avis = service.getById(id);
            return ResponseEntity.ok(avis);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Avis> create(@RequestBody Avis avis) {
        Avis createdAvis = service.create(avis);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAvis);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Avis> update(@PathVariable Long id, @RequestBody Avis avis) {
        try {
            Avis updatedAvis = service.update(id, avis);
            return ResponseEntity.ok(updatedAvis);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/voyage/{voyageId}")
    public ResponseEntity<List<Avis>> getByVoyageId(@PathVariable Long voyageId) {
        List<Avis> avisList = service.getByVoyageId(voyageId);
        if (avisList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(avisList);
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Avis>> getByClientId(@PathVariable Long clientId) {
        List<Avis> avisList = service.getByClientId(clientId);
        if (avisList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(avisList);
    }

    // Endpoint pour retourner un avis avec ses détails voyage et utilisateur
    @GetMapping("/{id}/details")
    public ResponseEntity<AvisDetailsResponse> getDetails(@PathVariable Long id) {
        try {
            Avis avis = service.getById(id);
            VoyageDTO voyage = service.getVoyageDetails(avis.getVoyageId());
            UtilisateurDTO utilisateur = service.getUtilisateurDetails(avis.getClientId());
            AvisDetailsResponse response = new AvisDetailsResponse(avis, voyage, utilisateur);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DTO interne pour réponse enrichie
    public static class AvisDetailsResponse {
        private Avis avis;
        private VoyageDTO voyage;
        private UtilisateurDTO utilisateur;

        public AvisDetailsResponse(Avis avis, VoyageDTO voyage, UtilisateurDTO utilisateur) {
            this.avis = avis;
            this.voyage = voyage;
            this.utilisateur = utilisateur;
        }

        public Avis getAvis() {
            return avis;
        }

        public void setAvis(Avis avis) {
            this.avis = avis;
        }

        public VoyageDTO getVoyage() {
            return voyage;
        }

        public void setVoyage(VoyageDTO voyage) {
            this.voyage = voyage;
        }

        public UtilisateurDTO getUtilisateur() {
            return utilisateur;
        }

        public void setUtilisateur(UtilisateurDTO utilisateur) {
            this.utilisateur = utilisateur;
        }
    }
}
