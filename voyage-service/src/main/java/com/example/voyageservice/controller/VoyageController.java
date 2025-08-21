package com.example.voyageservice.controller;


import com.example.voyageservice.Entities.Voyage;
import com.example.voyageservice.service.VoyageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/api/voyages")
public class VoyageController {

    @Autowired
    private VoyageService voyageService;

    // -------------------
    // Create Voyage avec image
    // -------------------
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Voyage> createVoyage(
            @RequestParam("titre") String titre,
            @RequestParam("description") String description,
            @RequestParam("destination") String destination,
            @RequestParam("prix") Double prix,
            @RequestParam("placesDisponibles") Integer placesDisponibles,
            @RequestParam("typeVoyage") Voyage.TypeVoyage typeVoyage,
            @RequestParam("dateDeDepart") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDeDepart,
            @RequestParam("dateRetour") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateRetour,
            @RequestParam("image") MultipartFile imageFile
    ) throws IOException {

        Voyage voyage = new Voyage();
        voyage.setTitre(titre);
        voyage.setDescription(description);
        voyage.setDestination(destination);
        voyage.setPrix(prix);
        voyage.setPlacesDisponibles(placesDisponibles);
        voyage.setTypeVoyage(typeVoyage);
        voyage.setDateDeDepart(dateDeDepart);
        voyage.setDateRetour(dateRetour);

        if (!imageFile.isEmpty()) {
            voyage.setImage(imageFile.getBytes());
        }

        Voyage saved = voyageService.createVoyage(voyage);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // -------------------
    // Get all Voyages
    // -------------------
    @GetMapping
    public List<Voyage> getAllVoyages() {
        return voyageService.getAllVoyages();
    }
    @PutMapping("/{id}/simple")
    public ResponseEntity<Voyage> updateVoyageSimple(@PathVariable Long id, @RequestBody Voyage updatedVoyage) {
        try {
            Voyage saved = voyageService.updateVoyage(id, updatedVoyage);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // -------------------
    // Get Voyage by ID
    // -------------------
    @GetMapping("/{id}")
    public ResponseEntity<Voyage> getVoyageById(@PathVariable Long id) {
        return voyageService.getVoyageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // -------------------
    // Update Voyage avec image
    // -------------------
    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<Voyage> updateVoyage(
            @PathVariable Long id,
            @RequestParam("titre") String titre,
            @RequestParam("description") String description,
            @RequestParam("destination") String destination,
            @RequestParam("prix") Double prix,
            @RequestParam("placesDisponibles") Integer placesDisponibles,
            @RequestParam("typeVoyage") Voyage.TypeVoyage typeVoyage,
            @RequestParam(value = "image", required = false) MultipartFile imageFile
    ) {
        try {
            Voyage voyage = new Voyage();
            voyage.setTitre(titre);
            voyage.setDescription(description);
            voyage.setDestination(destination);
            voyage.setPrix(prix);
            voyage.setPlacesDisponibles(placesDisponibles);
            voyage.setTypeVoyage(typeVoyage);

            if (imageFile != null && !imageFile.isEmpty()) {
                voyage.setImage(imageFile.getBytes());
            }

            Voyage saved = voyageService.updateVoyage(id, voyage);
            return new ResponseEntity<>(saved, HttpStatus.OK);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // -------------------
    // Delete Voyage
    // -------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoyage(@PathVariable Long id) {
        try {
            voyageService.deleteVoyage(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
