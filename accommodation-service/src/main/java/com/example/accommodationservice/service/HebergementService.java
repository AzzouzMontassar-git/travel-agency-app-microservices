package com.example.accommodationservice.service;

import com.example.accommodationservice.Entities.Hebergement;
import java.util.List;

public interface HebergementService {
    List<Hebergement> getAll();
    Hebergement getById(Long id);
    Hebergement create(Hebergement h);
    Hebergement update(Long id, Hebergement h);
    void delete(Long id);
    List<Hebergement> getByVoyageId(Long voyageId);
}
