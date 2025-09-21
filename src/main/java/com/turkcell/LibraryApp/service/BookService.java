package com.turkcell.LibraryApp.service;

import java.util.List;
import java.util.Optional;

import com.turkcell.LibraryApp.entity.Book;

public interface BookService {
    List<Book> getAllBooks();
    Optional<Book> getBookById(Long id);
    Book createBook(Book book);
    Book updateBook(Long id, Book bookDetails);
    void deleteBook(Long id);
    boolean existsById(Long id);
    List<Book> getBooksByAuthor(Long authorId);
    List<Book> getBooksByCategory(Long categoryId);
    
    // New methods for book management
    List<Book> findBooksByIsbn(String isbn);
    List<Book> findBooksByTitleContaining(String title);
    List<Book> findBooksByAuthor(String author);
    List<Book> findBooksWithAvailableCopies();
}
