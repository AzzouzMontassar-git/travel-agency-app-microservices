package com.example.accommodationservice.service.Impl;

import com.example.accommodationservice.Entities.Hebergement;
import com.example.accommodationservice.DTO.VoyageDTO;
import com.example.accommodationservice.client.VoyageClient;
import com.example.accommodationservice.repository.HebergementRepository;
import com.example.accommodationservice.service.HebergementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HebergementServiceImpl implements HebergementService {

    @Autowired
    private HebergementRepository repository;

    @Autowired
    private VoyageClient voyageClient;

    @Override
    public List<Hebergement> getAll() {
        return repository.findAll();
    }

    @Override
    public Hebergement getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hebergement non trouvé"));
    }

    @Override
    public Hebergement create(Hebergement h) {
        return repository.save(h);
    }

    @Override
    public Hebergement update(Long id, Hebergement h) {
        Hebergement existing = getById(id);
        existing.setNom(h.getNom());
        existing.setAdresse(h.getAdresse());
        existing.setType(h.getType());
        existing.setNombreEtoiles(h.getNombreEtoiles());
        existing.setVoyageId(h.getVoyageId());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Hebergement> getByVoyageId(Long voyageId) {
        return repository.findByVoyageId(voyageId);
    }

    public VoyageDTO getVoyageDetails(Long hebergementId) {
        Hebergement hebergement = getById(hebergementId);
        return voyageClient.getVoyageById(hebergement.getVoyageId());
    }
}
