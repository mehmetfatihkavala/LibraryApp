package com.turkcell.LibraryApp.service;

import java.util.List;
import java.util.Optional;

import com.turkcell.LibraryApp.entity.Author;

public interface AuthorService {
    List<Author> getAllAuthors();
    Optional<Author> getAuthorById(Long id);
    Author createAuthor(Author author);
    Author updateAuthor(Long id, Author authorDetails);
    void deleteAuthor(Long id);
    boolean existsById(Long id);
    
    // Custom query methods
    List<Author> findAuthorsByNameContaining(String name);
    List<Author> findAuthorsWithMoreThanBooks(int bookCount);
}
