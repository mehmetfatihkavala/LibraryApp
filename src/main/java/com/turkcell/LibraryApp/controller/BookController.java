package com.turkcell.LibraryApp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.dto.request.BookCreateRequest;
import com.turkcell.LibraryApp.dto.response.BookResponseDto;
import com.turkcell.LibraryApp.entity.Book;
import com.turkcell.LibraryApp.mapper.BookMapper;
import com.turkcell.LibraryApp.rules.BookBusinessRules;
import com.turkcell.LibraryApp.service.AuthorService;
import com.turkcell.LibraryApp.service.BookCategoryService;
import com.turkcell.LibraryApp.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;
    
    @Autowired
    private BookMapper bookMapper;
    
    @Autowired
    private BookBusinessRules bookBusinessRules;
    
    @Autowired
    private AuthorService authorService;
    
    @Autowired
    private BookCategoryService categoryService;

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@Valid @RequestBody BookCreateRequest request) {
        // Business rules validation
        bookBusinessRules.bookShouldNotExistWithSameIsbn(request.getIsbn());
        bookBusinessRules.availableCopiesShouldNotExceedTotal(new Book() {{
            setAvailableCopies(request.getAvailableCopies());
            setTotalCopies(request.getTotalCopies());
        }});
        bookBusinessRules.availableCopiesShouldNotBeNegative(new Book() {{
            setAvailableCopies(request.getAvailableCopies());
        }});
        bookBusinessRules.totalCopiesShouldNotBeNegative(new Book() {{
            setTotalCopies(request.getTotalCopies());
        }});
        
        Book book = bookMapper.toBook(request);
        
        // Set Author and Category based on IDs from request
        book.setAuthor(authorService.getAuthorById(request.getAuthorId())
                .orElseThrow(() -> new BusinessException("Author not found with ID: " + request.getAuthorId())));
        book.setCategory(categoryService.getCategoryById(request.getCategoryId())
                .orElseThrow(() -> new BusinessException("Category not found with ID: " + request.getCategoryId())));
        
        Book createdBook = bookService.createBook(book);
        BookResponseDto response = bookMapper.toBookResponseDto(createdBook);
        
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/copies")
    public ResponseEntity<BookResponseDto> updateBookCopies(
            @PathVariable Long id, 
            @RequestParam String delta) {
        
        Book book = bookBusinessRules.bookShouldExistWithGivenId(id);
        
        int deltaValue = Integer.parseInt(delta);
        int newTotalCopies = book.getTotalCopies() + deltaValue;
        int newAvailableCopies = book.getAvailableCopies() + deltaValue;
        
        if (newTotalCopies < 0 || newAvailableCopies < 0) {
            return ResponseEntity.badRequest().build();
        }
        
        book.setTotalCopies(newTotalCopies);
        book.setAvailableCopies(newAvailableCopies);
        
        Book updatedBook = bookService.updateBook(id, book);
        BookResponseDto response = bookMapper.toBookResponseDto(updatedBook);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getBooks(
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Boolean available) {
        
        List<Book> books;
        if (isbn != null) {
            books = bookService.findBooksByIsbn(isbn);
        } else if (title != null) {
            books = bookService.findBooksByTitleContaining(title);
        } else if (author != null) {
            books = bookService.findBooksByAuthor(author);
        } else if (available != null && available) {
            books = bookService.findBooksWithAvailableCopies();
        } else {
            books = bookService.getAllBooks();
        }
        
        List<BookResponseDto> responses = bookMapper.toBookResponseDtoList(books);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        Optional<Book> book = bookService.getBookById(id);
        return book.map(b -> ResponseEntity.ok(bookMapper.toBookResponseDto(b)))
                  .orElse(ResponseEntity.notFound().build());
    }
}