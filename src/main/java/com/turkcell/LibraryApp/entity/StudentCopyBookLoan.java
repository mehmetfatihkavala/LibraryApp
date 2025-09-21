package com.turkcell.LibraryApp.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.turkcell.LibraryApp.entity.enums.LoanStatus;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "studentcopybookloan")
public class StudentCopyBookLoan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "studentid", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "copyid", nullable = false)
    private CopyBook copyBook;
    
    @Column(name = "loandate", nullable = false)
    private LocalDateTime loanDate;
    
    @Column(name = "duedate", nullable = false)
    private LocalDateTime dueDate;
    
    @Column(name = "returndate")
    private LocalDateTime returnDate;
    
    @Column(name = "isreturned", nullable = false)
    private Boolean isReturned = false;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private LoanStatus status = LoanStatus.OPEN;
    
    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Fine> fines;
    
    // Constructors
    public StudentCopyBookLoan() {}
    
    public StudentCopyBookLoan(Student student, CopyBook copyBook, LocalDateTime loanDate) {
        this.student = student;
        this.copyBook = copyBook;
        this.loanDate = loanDate;
        this.isReturned = false;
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
    
    public CopyBook getCopyBook() {
        return copyBook;
    }
    
    public void setCopyBook(CopyBook copyBook) {
        this.copyBook = copyBook;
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
    
    public List<Fine> getFines() {
        return fines;
    }
    
    public void setFines(List<Fine> fines) {
        this.fines = fines;
    }
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    
    public LoanStatus getStatus() {
        return status;
    }
    
    public void setStatus(LoanStatus status) {
        this.status = status;
    }
}
