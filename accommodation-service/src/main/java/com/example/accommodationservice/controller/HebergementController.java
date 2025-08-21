package com.example.accommodationservice.controller;

import com.example.accommodationservice.Entities.Hebergement;
import com.example.accommodationservice.service.HebergementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hebergements")
public class HebergementController {

    private final HebergementService service;

    public HebergementController(HebergementService service) {
        this.service = service;
    }

    @GetMapping
    public List<Hebergement> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Hebergement getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Hebergement create(@RequestBody Hebergement h) {
        return service.create(h);
    }

    @PutMapping("/{id}")
    public Hebergement update(@PathVariable Long id, @RequestBody Hebergement h) {
        return service.update(id, h);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/voyage/{voyageId}")
    public List<Hebergement> getByVoyageId(@PathVariable Long voyageId) {
        return service.getByVoyageId(voyageId);
    }
}
