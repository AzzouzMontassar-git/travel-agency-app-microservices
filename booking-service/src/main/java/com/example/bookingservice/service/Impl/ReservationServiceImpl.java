package com.example.bookingservice.service.Impl;


import com.example.bookingservice.Entities.Reservation;
import com.example.bookingservice.client.UserClient;
import com.example.bookingservice.client.VoyageClient;
import com.example.bookingservice.DTO.UserDTO;
import com.example.bookingservice.DTO.VoyageDTO;
import com.example.bookingservice.repository.ReservationRepository;
import com.example.bookingservice.service.ReservationService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private UserClient userClient;

    @Autowired
    private VoyageClient voyageClient;

    @Override
    public Reservation createReservation(Reservation reservation) {
        // Vérifier l'utilisateur
        UserDTO user = userClient.getUserById(reservation.getClientId());
        if (user == null) {
            throw new RuntimeException("Utilisateur introuvable");
        }

        // Vérifier le voyage
        VoyageDTO voyage = voyageClient.getVoyageById(reservation.getVoyageId());
        if (voyage == null || voyage.getPlacesDisponibles() < reservation.getNombrePersonnes()) {
            throw new RuntimeException("Voyage introuvable ou places insuffisantes");
        }

        // Calcul montant total
        reservation.setMontantTotal(reservation.getNombrePersonnes() * voyage.getPrix());
        reservation.setDateReservation(new Date());
        reservation.setStatut("EN_ATTENTE");

        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        Optional<Reservation> optional = reservationRepository.findById(id);
        return optional.orElseThrow(() -> new RuntimeException("Reservation introuvable"));
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public void cancelReservation(Long id) {
        Reservation reservation = getReservationById(id);
        reservation.setStatut("ANNULEE");
        reservationRepository.save(reservation);
    }
    @Override
    public void confirmReservation(Long id) {
        Reservation reservation = getReservationById(id);

        if (!"EN_ATTENTE".equals(reservation.getStatut())) {
            throw new RuntimeException("Seules les réservations en attente peuvent être confirmées");
        }

        VoyageDTO voyage = voyageClient.getVoyageById(reservation.getVoyageId());
        if (voyage == null || voyage.getPlacesDisponibles() < reservation.getNombrePersonnes()) {
            throw new RuntimeException("Voyage introuvable ou places insuffisantes");
        }

        // Mise à jour du statut
        reservation.setStatut("CONFIRMEE");
        reservationRepository.save(reservation);

        // Mise à jour des places disponibles dans le microservice Voyage
        voyage.setPlacesDisponibles(voyage.getPlacesDisponibles() - reservation.getNombrePersonnes());
        voyageClient.updateVoyage(voyage.getId(), voyage); // méthode à créer dans VoyageClient
    }

}
