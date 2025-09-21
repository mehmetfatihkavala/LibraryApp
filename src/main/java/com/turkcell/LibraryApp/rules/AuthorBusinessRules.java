package com.turkcell.LibraryApp.rules;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.entity.Author;
import com.turkcell.LibraryApp.repository.AuthorRepository;

@Component
public class AuthorBusinessRules
{
    private final AuthorRepository authorRepository;

    public AuthorBusinessRules(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Author authorShouldExistWithGivenId(Long id) {
        return authorRepository
                .findById(id)
                .orElseThrow(() -> new BusinessException("Author with id " + id + " not found"));
    }

    public void authorShouldNotExistWithSameNameAndLastname(String name, String lastname) {
        Author author = authorRepository.findByNameAndLastname(name, lastname).orElse(null);
        if (author != null) {
            throw new BusinessException("Author with name " + name + " " + lastname + " already exists");
        }
    }
}
