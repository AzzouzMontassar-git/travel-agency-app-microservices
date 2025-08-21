package com.example.bookingservice.client;


import com.example.bookingservice.DTO.VoyageDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "voyage-service")
public interface VoyageClient {
    @GetMapping("/api/voyages/{id}")
    VoyageDTO getVoyageById(@PathVariable Long id);
    @PutMapping("/api/voyages/{id}/simple")
    VoyageDTO updateVoyage(@PathVariable Long id, @RequestBody VoyageDTO voyage);

}
