package com.turkcell.LibraryApp.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class ReservationCreateRequest {
    
    @NotNull(message = "Student ID is required")
    private Long studentId;
    
    @NotNull(message = "Copy Book ID is required")
    private Long copyBookId;
    
    private LocalDateTime reservationDate;
    private LocalDateTime expireAt;
    
    // Constructors
    public ReservationCreateRequest() {}
    
    // Getters and Setters
    public Long getStudentId() {
        return studentId;
    }
    
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    
    public Long getCopyBookId() {
        return copyBookId;
    }
    
    public void setCopyBookId(Long copyBookId) {
        this.copyBookId = copyBookId;
    }
    
    public LocalDateTime getReservationDate() {
        return reservationDate;
    }
    
    public void setReservationDate(LocalDateTime reservationDate) {
        this.reservationDate = reservationDate;
    }
    
    public LocalDateTime getExpireAt() {
        return expireAt;
    }
    
    public void setExpireAt(LocalDateTime expireAt) {
        this.expireAt = expireAt;
    }
}
