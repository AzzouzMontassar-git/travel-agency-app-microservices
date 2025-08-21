package com.example.avisservice.service;

import com.example.avisservice.Entities.Avis;
import com.example.avisservice.DTO.VoyageDTO;
import com.example.avisservice.DTO.UtilisateurDTO;

import java.util.List;

public interface AvisService {

    List<Avis> getAll();

    Avis getById(Long id);

    Avis create(Avis avis);

    Avis update(Long id, Avis avis);

    void delete(Long id);

    List<Avis> getByVoyageId(Long voyageId);

    List<Avis> getByClientId(Long clientId);

    // Ajout des méthodes pour récupérer les détails voyage et utilisateur
    VoyageDTO getVoyageDetails(Long voyageId);

    UtilisateurDTO getUtilisateurDetails(Long clientId);
}
