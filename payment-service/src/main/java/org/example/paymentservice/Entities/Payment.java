package org.example.paymentservice.Entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.util.Date;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Identifiant unique du paiement

    @Column(nullable = false)
    private Double amount;  // Montant du paiement

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;  // Méthode de paiement (CREDIT_CARD, PAYPAL, etc.)

    @Column(nullable = false)
    private String status;  // Statut du paiement (SUCCESS, PENDING, FAILED, etc.)

    @Column(nullable = false)
    private Date date;  // Date de traitement du paiement

    @Column(nullable = false)
    private Long reservationId;  // ID de la réservation liée à ce paiement



    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }
}
