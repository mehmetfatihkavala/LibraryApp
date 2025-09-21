package com.turkcell.LibraryApp.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class LoanRequestDto {
    
    @NotNull(message = "Student ID is required")
    private Long studentId;
    
    @NotNull(message = "Copy Book ID is required")
    private Long copyBookId;
    
    private LocalDateTime loanDate;
    private LocalDateTime returnDate;
    private Boolean isReturned;
    
    // Constructors
    public LoanRequestDto() {}
    
    public LoanRequestDto(Long studentId, Long copyBookId) {
        this.studentId = studentId;
        this.copyBookId = copyBookId;
    }
    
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
