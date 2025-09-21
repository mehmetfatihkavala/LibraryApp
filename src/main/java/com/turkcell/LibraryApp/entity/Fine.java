package com.turkcell.LibraryApp.entity;

import java.time.LocalDateTime;

import com.turkcell.LibraryApp.entity.enums.FineType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "fines")
public class Fine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fineid")
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "studentid", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "borrowid", nullable = false)
    private StudentCopyBookLoan loan;
    
    @Column(name = "amount", nullable = false)
    private Double amount;
    
    @Column(name = "ispaid", nullable = false)
    private Boolean isPaid = false;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "fine_type", nullable = false)
    private FineType fineType;
    
    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;
    
    @Column(name = "daily_rate")
    private Double dailyRate;
    
    // Constructors
    public Fine() {}
    
    public Fine(Student student, StudentCopyBookLoan loan, Double amount) {
        this.student = student;
        this.loan = loan;
        this.amount = amount;
        this.isPaid = false;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public void setStudent(Student student) {
        this.student = student;
    }
    
    public StudentCopyBookLoan getLoan() {
        return loan;
    }
    
    public void setLoan(StudentCopyBookLoan loan) {
        this.loan = loan;
    }
    
    public Double getAmount() {
        return amount;
    }
    
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    
    public Boolean getIsPaid() {
        return isPaid;
    }
    
    public void setIsPaid(Boolean isPaid) {
        this.isPaid = isPaid;
    }
    
    public FineType getFineType() {
        return fineType;
    }
    
    public void setFineType(FineType fineType) {
        this.fineType = fineType;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
    
    public Double getDailyRate() {
        return dailyRate;
    }
    
    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }
}

