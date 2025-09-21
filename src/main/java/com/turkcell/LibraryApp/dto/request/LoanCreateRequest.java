package com.turkcell.LibraryApp.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class LoanCreateRequest {
    
    @NotNull(message = "Student ID is required")
    private Long studentId;
    
    @NotNull(message = "Copy Book ID is required")
    private Long copyBookId;
    
    private LocalDateTime loanDate;
    private LocalDateTime dueDate;
    
    // Constructors
    public LoanCreateRequest() {}
    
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
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
}
