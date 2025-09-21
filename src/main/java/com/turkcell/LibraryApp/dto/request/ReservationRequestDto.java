package com.turkcell.LibraryApp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ReservationRequestDto {
    
    @NotNull(message = "Student ID is required")
    private Long studentId;
    
    @NotNull(message = "Copy Book ID is required")
    private Long copyBookId;
    
    @NotBlank(message = "Status is required")
    private String status;
    
    // Constructors
    public ReservationRequestDto() {}
    
    public ReservationRequestDto(Long studentId, Long copyBookId, String status) {
        this.studentId = studentId;
        this.copyBookId = copyBookId;
        this.status = status;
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
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}
