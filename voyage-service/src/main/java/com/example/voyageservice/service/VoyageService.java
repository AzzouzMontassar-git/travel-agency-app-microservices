package com.example.voyageservice.service;

import com.example.voyageservice.Entities.Voyage;
import java.util.List;
import java.util.Optional;

public interface VoyageService {

    Voyage createVoyage(Voyage voyage);

    List<Voyage> getAllVoyages();

    Optional<Voyage> getVoyageById(Long id);

    Voyage updateVoyage(Long id, Voyage voyage);

    void deleteVoyage(Long id);
}
