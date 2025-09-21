package com.turkcell.LibraryApp.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class LoanReturnRequest {
    
    @NotNull(message = "Loan ID is required")
    private Long loanId;
    
    private LocalDateTime returnDate;
    
    // Constructors
    public LoanReturnRequest() {}
    
    // Getters and Setters
    public Long getLoanId() {
        return loanId;
    }
    
    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }
    
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
}
