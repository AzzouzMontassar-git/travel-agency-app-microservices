package com.example.accommodationservice.repository;

import com.example.accommodationservice.Entities.Hebergement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HebergementRepository extends JpaRepository<Hebergement, Long> {
    List<Hebergement> findByVoyageId(Long voyageId);
}
