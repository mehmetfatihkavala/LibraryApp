package com.turkcell.LibraryApp.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorId(Long authorId);
    List<Book> findByCategoryId(Long categoryId);
    
    // Custom query: Find book by title and author ID
    @Query("SELECT b FROM Book b WHERE b.title = :title AND b.author.id = :authorId")
    Optional<Book> findByTitleAndAuthorId(@Param("title") String title, @Param("authorId") Long authorId);
    
    // Custom query: Find books published after a specific date
    @Query("SELECT b FROM Book b WHERE b.publicationDate > :date ORDER BY b.publicationDate DESC")
    List<Book> findBooksPublishedAfter(@Param("date") LocalDate date);
    
    // Custom query: Find books by title containing text (case insensitive)
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Book> findBooksByTitleContaining(@Param("title") String title);
    
    // Custom query: Find books with available copies
    @Query("SELECT DISTINCT b FROM Book b JOIN b.copyBooks cb WHERE cb.id NOT IN (SELECT scl.copyBook.id FROM StudentCopyBookLoan scl WHERE scl.isReturned = false)")
    List<Book> findBooksWithAvailableCopies();
    
    // Find book by ISBN
    Optional<Book> findByIsbn(String isbn);
}
