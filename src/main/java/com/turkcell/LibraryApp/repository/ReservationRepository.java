package com.turkcell.LibraryApp.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.Reservation;
import com.turkcell.LibraryApp.entity.enums.ReservationStatus;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByStudentId(Long studentId);
    List<Reservation> findByStatus(ReservationStatus status);
    List<Reservation> findByCopyBookBookId(Long bookId);
    
    @Query("SELECT r FROM Reservation r WHERE r.copyBook.book.id = :bookId AND r.status = :status ORDER BY r.reservationDate ASC")
    List<Reservation> findByCopyBookBookIdAndStatusOrderByReservationDateAsc(@Param("bookId") Long bookId, @Param("status") ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.status = :status AND r.expireAt < :now")
    List<Reservation> findByStatusAndExpireAtBefore(@Param("status") ReservationStatus status, @Param("now") LocalDateTime now);
}
