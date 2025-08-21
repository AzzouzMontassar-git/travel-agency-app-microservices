package org.example.paymentservice.service;

import org.example.paymentservice.DTO.ReservationDTO;
import org.example.paymentservice.Entities.Payment;
import org.example.paymentservice.repository.PaymentRepository;
import org.example.paymentservice.client.ReservationClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ReservationClient reservationClient;

    @Override
    public Payment processPayment(Long reservationId, Payment payment) {
        // Vérifier si la réservation existe via le service Reservation
        ReservationDTO reservation = reservationClient.getReservationById(reservationId);

        if (reservation == null) {
            throw new RuntimeException("Réservation introuvable avec ID: " + reservationId);
        }

        // Associer le paiement à la réservation
        payment.setReservationId(reservationId);
        payment.setDate(new Date());
        payment.setStatus("SUCCESS"); // tu peux mettre PENDING ou FAILED selon ta logique

        // Sauvegarde en base
        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable avec ID: " + id));
    }
}
