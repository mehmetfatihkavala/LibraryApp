package com.turkcell.LibraryApp.dto.response;

public class ReservationResponseDto {
    
    private Long reservationId;
    private String studentName;
    private String studentLastname;
    private String bookTitle;
    private String authorName;
    private String status;
    
    // Constructors
    public ReservationResponseDto() {}
    
    public ReservationResponseDto(Long reservationId, String studentName, String studentLastname, 
                                String bookTitle, String authorName, String status) {
        this.reservationId = reservationId;
        this.studentName = studentName;
        this.studentLastname = studentLastname;
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public String getStudentLastname() {
        return studentLastname;
    }
    
    public void setStudentLastname(String studentLastname) {
        this.studentLastname = studentLastname;
    }
    
    public String getBookTitle() {
        return bookTitle;
    }
    
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    
    public String getAuthorName() {
        return authorName;
    }
    
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}
