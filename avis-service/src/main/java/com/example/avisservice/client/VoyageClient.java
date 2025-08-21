package com.example.avisservice.client;

import com.example.avisservice.DTO.VoyageDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "voyage-service")  // nom du service enregistré dans Eureka
public interface VoyageClient {

    @GetMapping("/api/voyages/{id}")
    VoyageDTO getVoyageById(@PathVariable("id") Long id);
}
