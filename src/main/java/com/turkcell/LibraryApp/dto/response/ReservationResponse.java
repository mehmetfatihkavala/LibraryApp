package com.turkcell.LibraryApp.dto.response;

import java.time.LocalDateTime;

import com.turkcell.LibraryApp.entity.enums.ReservationStatus;

public class ReservationResponse {
    
    private Long reservationId;
    private Long studentId;
    private String studentName;
    private Long copyBookId;
    private String bookTitle;
    private ReservationStatus status;
    private LocalDateTime reservationDate;
    private LocalDateTime expireAt;
    
    // Constructors
    public ReservationResponse() {}
    
    // Getters and Setters
    public Long getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }
    
    public Long getStudentId() {
        return studentId;
    }
    
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public Long getCopyBookId() {
        return copyBookId;
    }
    
    public void setCopyBookId(Long copyBookId) {
        this.copyBookId = copyBookId;
    }
    
    public String getBookTitle() {
        return bookTitle;
    }
    
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    
    public ReservationStatus getStatus() {
        return status;
    }
    
    public void setStatus(ReservationStatus status) {
        this.status = status;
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
