package com.turkcell.LibraryApp.rules;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.entity.Reservation;
import com.turkcell.LibraryApp.entity.enums.ReservationStatus;
import com.turkcell.LibraryApp.repository.ReservationRepository;

@Component
public class ReservationBusinessRules
{
    private final ReservationRepository reservationRepository;

    public ReservationBusinessRules(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public Reservation reservationShouldExistWithGivenId(Long id) {
        return reservationRepository
                .findById(id)
                .orElseThrow(() -> new BusinessException("Reservation with id " + id + " not found"));
    }

    public void reservationShouldBeActive(Reservation reservation) {
        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            throw new BusinessException("Only active reservations can be cancelled");
        }
    }

    public void reservationShouldNotBeExpired(Reservation reservation) {
        if (reservation.getExpireAt() != null && LocalDateTime.now().isAfter(reservation.getExpireAt())) {
            throw new BusinessException("Reservation has expired");
        }
    }

    public List<Reservation> getNextActiveReservationForBook(Long bookId) {
        return reservationRepository.findByCopyBookBookIdAndStatusOrderByReservationDateAsc(bookId, ReservationStatus.ACTIVE);
    }

    public void setReservationExpiration(Reservation reservation, int hours) {
        reservation.setExpireAt(LocalDateTime.now().plusHours(hours));
    }

    public void cancelExpiredReservations() {
        List<Reservation> expiredReservations = reservationRepository
                .findByStatusAndExpireAtBefore(ReservationStatus.ACTIVE, LocalDateTime.now());
        
        for (Reservation reservation : expiredReservations) {
            reservation.setStatus(ReservationStatus.CANCELLED);
            reservationRepository.save(reservation);
        }
    }
}