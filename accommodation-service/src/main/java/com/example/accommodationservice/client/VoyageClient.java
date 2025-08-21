package com.example.accommodationservice.client;

import com.example.accommodationservice.DTO.VoyageDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "voyage-service")
public interface VoyageClient {

    @GetMapping("/api/voyages/{id}")
    VoyageDTO getVoyageById(@PathVariable("id") Long id);
}
