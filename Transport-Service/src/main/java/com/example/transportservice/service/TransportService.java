package com.example.transportservice.service;

import com.example.transportservice.Entities.Transport;
import com.example.transportservice.DTO.VoyageDTO;

import java.util.List;

public interface TransportService {
    List<Transport> getAll();
    Transport getById(Long id);
    Transport create(Transport transport);
    Transport update(Long id, Transport transport);
    void delete(Long id);
    List<Transport> getByVoyageId(Long voyageId);
    VoyageDTO getVoyageDetails(Long transportId);
}
