package com.example.transportservice.repository;


import com.example.transportservice.Entities.Transport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransportRepository extends JpaRepository<Transport, Long> {
    List<Transport> findByVoyageId(Long voyageId);
}
