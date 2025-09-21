package com.turkcell.LibraryApp.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.turkcell.LibraryApp.dto.request.ReservationCreateRequest;
import com.turkcell.LibraryApp.dto.response.ReservationResponse;
import com.turkcell.LibraryApp.entity.Reservation;
import com.turkcell.LibraryApp.rules.ReservationBusinessRules;
import com.turkcell.LibraryApp.service.ReservationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private ReservationBusinessRules reservationBusinessRules;

    @PostMapping
    public ResponseEntity<ReservationResponse> createReservation(@Valid @RequestBody ReservationCreateRequest request) {
        Reservation reservation = new Reservation();
        reservation.setReservationDate(request.getReservationDate() != null ? 
                                     request.getReservationDate() : LocalDateTime.now());
        reservation.setExpireAt(request.getExpireAt());
        
        Reservation createdReservation = reservationService.createReservation(reservation);
        ReservationResponse response = new ReservationResponse();
        // Map reservation to response
        response.setReservationId(createdReservation.getId());
        response.setStudentId(createdReservation.getStudent().getId());
        response.setCopyBookId(createdReservation.getCopyBook().getId());
        response.setStatus(createdReservation.getStatus());
        response.setReservationDate(createdReservation.getReservationDate());
        response.setExpireAt(createdReservation.getExpireAt());
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancelReservation(@PathVariable Long id) {
        Reservation reservation = reservationBusinessRules.reservationShouldExistWithGivenId(id);
        reservationBusinessRules.reservationShouldBeActive(reservation);
        
        reservation.setStatus(com.turkcell.LibraryApp.entity.enums.ReservationStatus.CANCELLED);
        Reservation cancelledReservation = reservationService.updateReservation(reservation);
        
        ReservationResponse response = new ReservationResponse();
        response.setReservationId(cancelledReservation.getId());
        response.setStatus(cancelledReservation.getStatus());
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/fulfill-next")
    public ResponseEntity<ReservationResponse> fulfillNextReservation(@RequestParam Long bookId) {
        List<Reservation> nextReservations = reservationBusinessRules.getNextActiveReservationForBook(bookId);
        
        if (nextReservations.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Reservation nextReservation = nextReservations.get(0);
        reservationBusinessRules.setReservationExpiration(nextReservation, 24); // 24 hours
        Reservation updatedReservation = reservationService.updateReservation(nextReservation);
        
        ReservationResponse response = new ReservationResponse();
        response.setReservationId(updatedReservation.getId());
        response.setStatus(updatedReservation.getStatus());
        response.setExpireAt(updatedReservation.getExpireAt());
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> getReservationById(@PathVariable Long id) {
        Reservation reservation = reservationBusinessRules.reservationShouldExistWithGivenId(id);
        
        ReservationResponse response = new ReservationResponse();
        response.setReservationId(reservation.getId());
        response.setStudentId(reservation.getStudent().getId());
        response.setCopyBookId(reservation.getCopyBook().getId());
        response.setStatus(reservation.getStatus());
        response.setReservationDate(reservation.getReservationDate());
        response.setExpireAt(reservation.getExpireAt());
        
        return ResponseEntity.ok(response);
    }
}