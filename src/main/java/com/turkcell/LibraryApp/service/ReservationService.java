package com.turkcell.LibraryApp.service;

import com.turkcell.LibraryApp.entity.Reservation;
import java.util.List;

public interface ReservationService {
    List<Reservation> getAllReservations();
    Reservation getReservationById(Long id);
    Reservation createReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Long id);
    boolean existsById(Long id);
    
    // New methods for reservation management
    List<Reservation> findReservationsByMemberId(Long memberId);
    List<Reservation> findReservationsByBookId(Long bookId);
    List<Reservation> findActiveReservations();
    List<Reservation> findExpiredReservations();
    void cancelExpiredReservations();
}