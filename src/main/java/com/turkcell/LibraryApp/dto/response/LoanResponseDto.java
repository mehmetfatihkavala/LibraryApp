package com.turkcell.LibraryApp.dto.response;

import java.time.LocalDateTime;

public class LoanResponseDto {
    
    private Long id;
    private String studentName;
    private String studentLastname;
    private String bookTitle;
    private String authorName;
    private LocalDateTime loanDate;
    private LocalDateTime returnDate;
    private Boolean isReturned;
    
    // Constructors
    public LoanResponseDto() {}
    
    public LoanResponseDto(Long id, String studentName, String studentLastname, String bookTitle, 
                          String authorName, LocalDateTime loanDate, LocalDateTime returnDate, Boolean isReturned) {
        this.id = id;
        this.studentName = studentName;
        this.studentLastname = studentLastname;
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.isReturned = isReturned;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public LocalDateTime getLoanDate() {
        return loanDate;
    }
    
    public void setLoanDate(LocalDateTime loanDate) {
        this.loanDate = loanDate;
    }
    
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
    
    public Boolean getIsReturned() {
        return isReturned;
    }
    
    public void setIsReturned(Boolean isReturned) {
        this.isReturned = isReturned;
    }
}
