package com.example.avisservice.service.Impl;

import com.example.avisservice.Entities.Avis;
import com.example.avisservice.client.UserClient;
import com.example.avisservice.client.VoyageClient;
import com.example.avisservice.DTO.UtilisateurDTO;
import com.example.avisservice.DTO.VoyageDTO;
import com.example.avisservice.repository.AvisRepository;
import com.example.avisservice.service.AvisService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvisServiceImpl implements AvisService {

    private final AvisRepository repository;
    private final VoyageClient voyageClient;
    private final UserClient userClient;

    public AvisServiceImpl(AvisRepository repository, VoyageClient voyageClient, UserClient userClient) {
        this.repository = repository;
        this.voyageClient = voyageClient;
        this.userClient = userClient;
    }

    @Override
    public List<Avis> getAll() {
        return repository.findAll();
    }

    @Override
    public Avis getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Avis non trouvé"));
    }

    @Override
    public Avis create(Avis avis) {
        return repository.save(avis);
    }

    @Override
    public Avis update(Long id, Avis avis) {
        Avis existing = getById(id);
        existing.setNote(avis.getNote());
        existing.setCommentaire(avis.getCommentaire());
        existing.setDateAvis(avis.getDateAvis());
        existing.setClientId(avis.getClientId());
        existing.setVoyageId(avis.getVoyageId());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Avis> getByVoyageId(Long voyageId) {
        return repository.findByVoyageId(voyageId);
    }

    @Override
    public List<Avis> getByClientId(Long clientId) {
        return repository.findByClientId(clientId);
    }

    // Récupérer détails voyage pour un avis
    public VoyageDTO getVoyageDetails(Long voyageId) {
        return voyageClient.getVoyageById(voyageId);
    }

    // Récupérer détails utilisateur pour un avis
    public UtilisateurDTO getUtilisateurDetails(Long clientId) {
        return userClient.getUserById(clientId);
    }
}
