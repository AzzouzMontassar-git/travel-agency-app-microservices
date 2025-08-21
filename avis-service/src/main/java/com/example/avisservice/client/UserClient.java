package com.example.avisservice.client;

import com.example.avisservice.DTO.UtilisateurDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "auth-service")  // nom du service dans Eureka
public interface UserClient {
    @GetMapping("/api/users/{id}")
    UtilisateurDTO getUserById(@PathVariable("id") Long id);
}
