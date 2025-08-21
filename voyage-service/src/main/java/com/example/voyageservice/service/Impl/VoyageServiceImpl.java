package com.example.voyageservice.service.Impl;

import com.example.voyageservice.Entities.Voyage;
import com.example.voyageservice.repository.*;
import com.example.voyageservice.service.VoyageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VoyageServiceImpl implements VoyageService {

    @Autowired
    private VoyageRepository voyageRepository;

    @Override
    public Voyage createVoyage(Voyage voyage) {
        return voyageRepository.save(voyage);
    }

    @Override
    public List<Voyage> getAllVoyages() {
        return voyageRepository.findAll();
    }

    @Override
    public Optional<Voyage> getVoyageById(Long id) {
        return voyageRepository.findById(id);
    }

    // VoyageServiceImpl
    public Voyage updateVoyage(Long id, Voyage updatedVoyage) {
        Voyage existing = getVoyageById(id)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable"));

        // MAJ uniquement les champs non-nuls
        if (updatedVoyage.getPlacesDisponibles() != null)
            existing.setPlacesDisponibles(updatedVoyage.getPlacesDisponibles());
        if (updatedVoyage.getPrix() != null)
            existing.setPrix(updatedVoyage.getPrix());
        if (updatedVoyage.getTitre() != null)
            existing.setTitre(updatedVoyage.getTitre());
        // … et pareil pour les autres champs

        return voyageRepository.save(existing);
    }

    @Override
    public void deleteVoyage(Long id) {
        if (voyageRepository.existsById(id)) {
            voyageRepository.deleteById(id);
        } else {
            throw new RuntimeException("Voyage non trouvé avec id: " + id);
        }
    }
}
