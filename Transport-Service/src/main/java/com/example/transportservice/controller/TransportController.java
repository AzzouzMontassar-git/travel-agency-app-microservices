package com.example.transportservice.controller;

import com.example.transportservice.Entities.Transport;
import com.example.transportservice.DTO.VoyageDTO;
import com.example.transportservice.service.TransportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transports")
public class TransportController {

    private final TransportService service;

    public TransportController(TransportService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transport> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Transport getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Transport create(@RequestBody Transport transport) {
        return service.create(transport);
    }

    @PutMapping("/{id}")
    public Transport update(@PathVariable Long id, @RequestBody Transport transport) {
        return service.update(id, transport);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/voyage/{voyageId}")
    public List<Transport> getByVoyageId(@PathVariable Long voyageId) {
        return service.getByVoyageId(voyageId);
    }

    @GetMapping("/{id}/voyage")
    public VoyageDTO getVoyageDetails(@PathVariable Long id) {
        return service.getVoyageDetails(id);
    }
}
