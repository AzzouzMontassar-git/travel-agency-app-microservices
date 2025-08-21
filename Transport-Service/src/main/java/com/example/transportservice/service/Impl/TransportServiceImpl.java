package com.example.transportservice.service.Impl;

import com.example.transportservice.client.VoyageClient;
import com.example.transportservice.Entities.Transport;
import com.example.transportservice.DTO.VoyageDTO;
import com.example.transportservice.repository.TransportRepository;
import com.example.transportservice.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository repository;

    @Autowired
    private VoyageClient voyageClient;

    @Override
    public List<Transport> getAll() {
        return repository.findAll();
    }

    @Override
    public Transport getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transport non trouvé"));
    }

    @Override
    public Transport create(Transport transport) {
        return repository.save(transport);
    }

    @Override
    public Transport update(Long id, Transport transport) {
        Transport existing = getById(id);
        existing.setType(transport.getType());
        existing.setCompagnie(transport.getCompagnie());
        existing.setDateDepart(transport.getDateDepart());
        existing.setVoyageId(transport.getVoyageId());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Transport> getByVoyageId(Long voyageId) {
        return repository.findByVoyageId(voyageId);
    }

    @Override
    public VoyageDTO getVoyageDetails(Long transportId) {
        Transport transport = getById(transportId);
        return voyageClient.getVoyageById(transport.getVoyageId());
    }
}
