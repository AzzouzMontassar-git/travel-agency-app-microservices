package org.example.paymentservice.service;

import org.example.paymentservice.Entities.Payment;

public interface PaymentService {
    Payment processPayment(Long reservationId, Payment payment);
    Payment getPaymentById(Long id);
}
