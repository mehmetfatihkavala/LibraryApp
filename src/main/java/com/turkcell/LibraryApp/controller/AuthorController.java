package com.turkcell.LibraryApp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.turkcell.LibraryApp.dto.request.AuthorRequestDto;
import com.turkcell.LibraryApp.dto.response.AuthorResponseDto;
import com.turkcell.LibraryApp.entity.Author;
import com.turkcell.LibraryApp.mapper.AuthorMapper;
import com.turkcell.LibraryApp.service.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;
    
    @Autowired
    private AuthorMapper authorMapper;

    @GetMapping
    public List<AuthorResponseDto> getAllAuthors() {
        List<Author> authors = authorService.getAllAuthors();
        return authorMapper.toAuthorResponseDtoList(authors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponseDto> getById(@PathVariable Long id) {
        Optional<Author> author = authorService.getAuthorById(id);
        return author.map(a -> ResponseEntity.ok(authorMapper.toAuthorResponseDto(a)))
                    .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AuthorResponseDto> add(@RequestBody AuthorRequestDto authorRequest) {
        Author author = authorMapper.toAuthor(authorRequest);
        Author createdAuthor = authorService.createAuthor(author);
        AuthorResponseDto response = authorMapper.toAuthorResponseDto(createdAuthor);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponseDto> update(@PathVariable Long id, @RequestBody AuthorRequestDto authorRequest) {
        Author author = authorMapper.toAuthor(authorRequest);
        Author updatedAuthor = authorService.updateAuthor(id, author);
        AuthorResponseDto response = authorMapper.toAuthorResponseDto(updatedAuthor);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.ok().build();
    }
    
    // Custom query endpoints
    @GetMapping("/search")
    public List<AuthorResponseDto> searchAuthors(@RequestParam String name) {
        List<Author> authors = authorService.findAuthorsByNameContaining(name);
        return authorMapper.toAuthorResponseDtoList(authors);
    }
    
    @GetMapping("/prolific")
    public List<AuthorResponseDto> getProlificAuthors(@RequestParam int bookCount) {
        List<Author> authors = authorService.findAuthorsWithMoreThanBooks(bookCount);
        return authorMapper.toAuthorResponseDtoList(authors);
    }
}

