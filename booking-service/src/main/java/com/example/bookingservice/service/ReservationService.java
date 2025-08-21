package com.example.bookingservice.service;


import com.example.bookingservice.Entities.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation createReservation(Reservation reservation);
    Reservation getReservationById(Long id);
    List<Reservation> getAllReservations();
    void cancelReservation(Long id);
    void confirmReservation(Long id);

}
