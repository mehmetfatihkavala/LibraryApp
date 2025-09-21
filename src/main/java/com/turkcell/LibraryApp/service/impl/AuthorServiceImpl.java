package com.turkcell.LibraryApp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.Author;
import com.turkcell.LibraryApp.repository.AuthorRepository;
import com.turkcell.LibraryApp.rules.AuthorBusinessRules;
import com.turkcell.LibraryApp.service.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;
    
    @Autowired
    private AuthorBusinessRules authorBusinessRules;

    @Override
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public Author createAuthor(Author author) {
        // Business rule: Check if author with same name and lastname exists
        authorBusinessRules.authorShouldNotExistWithSameNameAndLastname(author.getName(), author.getLastname());
        return authorRepository.save(author);
    }

    @Override
    public Author updateAuthor(Long id, Author authorDetails) {
        // Business rule: Check if author exists
        Author existingAuthor = authorBusinessRules.authorShouldExistWithGivenId(id);
        
        // Check if new name and lastname combination already exists (excluding current author)
        if (!existingAuthor.getName().equals(authorDetails.getName()) || 
            !existingAuthor.getLastname().equals(authorDetails.getLastname())) {
            authorBusinessRules.authorShouldNotExistWithSameNameAndLastname(authorDetails.getName(), authorDetails.getLastname());
        }
        
        existingAuthor.setName(authorDetails.getName());
        existingAuthor.setLastname(authorDetails.getLastname());
        return authorRepository.save(existingAuthor);
    }

    @Override
    public void deleteAuthor(Long id) {
        // Business rule: Check if author exists
        authorBusinessRules.authorShouldExistWithGivenId(id);
        authorRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return authorRepository.existsById(id);
    }
    
    // New methods using custom queries
    public List<Author> findAuthorsByNameContaining(String name) {
        return authorRepository.findAuthorsByNameContaining(name);
    }
    
    public List<Author> findAuthorsWithMoreThanBooks(int bookCount) {
        return authorRepository.findAuthorsWithMoreThanBooks(bookCount);
    }
}
