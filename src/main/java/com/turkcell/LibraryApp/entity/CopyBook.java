package com.turkcell.LibraryApp.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "copybooks")
public class CopyBook {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bookid", nullable = false)
    private Book book;
    
    @OneToMany(mappedBy = "copyBook", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<StudentCopyBookLoan> loans;
    
    @OneToMany(mappedBy = "copyBook", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations;
    
    // Constructors
    public CopyBook() {}
    
    public CopyBook(Book book) {
        this.book = book;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Book getBook() {
        return book;
    }
    
    public void setBook(Book book) {
        this.book = book;
    }
    
    public List<StudentCopyBookLoan> getLoans() {
        return loans;
    }
    
    public void setLoans(List<StudentCopyBookLoan> loans) {
        this.loans = loans;
    }
    
    public List<Reservation> getReservations() {
        return reservations;
    }
    
    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
}
