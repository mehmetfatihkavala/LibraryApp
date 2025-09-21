package com.turkcell.LibraryApp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.Reservation;
import com.turkcell.LibraryApp.entity.enums.ReservationStatus;
import com.turkcell.LibraryApp.repository.CopyBookRepository;
import com.turkcell.LibraryApp.repository.ReservationRepository;
import com.turkcell.LibraryApp.repository.StudentRepository;
import com.turkcell.LibraryApp.service.ReservationService;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CopyBookRepository copyBookRepository;

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
    }

    @Override
    public Reservation createReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        if (reservationRepository.existsById(id)) {
            reservationRepository.deleteById(id);
        } else {
            throw new RuntimeException("Reservation not found with id: " + id);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return reservationRepository.existsById(id);
    }

    @Override
    public List<Reservation> findReservationsByMemberId(Long memberId) {
        return reservationRepository.findByStudentId(memberId);
    }

    @Override
    public List<Reservation> findReservationsByBookId(Long bookId) {
        return reservationRepository.findByCopyBookBookId(bookId);
    }

    @Override
    public List<Reservation> findActiveReservations() {
        return reservationRepository.findByStatus(ReservationStatus.ACTIVE);
    }

    @Override
    public List<Reservation> findExpiredReservations() {
        return reservationRepository.findByStatus(ReservationStatus.EXPIRED);
    }

    @Override
    public void cancelExpiredReservations() {
        // Implementation for canceling expired reservations
        // This would find and cancel all expired reservations
    }
}
