package com.turkcell.LibraryApp.rules;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.entity.Book;
import com.turkcell.LibraryApp.entity.enums.BookStatus;
import com.turkcell.LibraryApp.repository.BookRepository;

@Component
public class BookBusinessRules
{
    private final BookRepository bookRepository;

    public BookBusinessRules(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book bookShouldExistWithGivenId(Long id) {
        return bookRepository
                .findById(id)
                .orElseThrow(() -> new BusinessException("Book with id " + id + " not found"));
    }

    public void bookShouldNotExistWithSameIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn).orElse(null);
        if (book != null) {
            throw new BusinessException("Book with ISBN " + isbn + " already exists");
        }
    }

    public void bookShouldBeActive(Book book) {
        if (book.getStatus() != BookStatus.ACTIVE) {
            throw new BusinessException("Inactive books cannot be borrowed or reserved");
        }
    }

    public void bookShouldHaveAvailableCopies(Book book) {
        if (book.getAvailableCopies() <= 0) {
            throw new BusinessException("No available copies of this book");
        }
    }

    public void bookShouldNotHaveAvailableCopies(Book book) {
        if (book.getAvailableCopies() > 0) {
            throw new BusinessException("Book has available copies, reservation not needed");
        }
    }

    public void availableCopiesShouldNotExceedTotal(Book book) {
        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new BusinessException("Available copies cannot exceed total copies");
        }
    }

    public void availableCopiesShouldNotBeNegative(Book book) {
        if (book.getAvailableCopies() < 0) {
            throw new BusinessException("Available copies cannot be negative");
        }
    }

    public void totalCopiesShouldNotBeNegative(Book book) {
        if (book.getTotalCopies() < 0) {
            throw new BusinessException("Total copies cannot be negative");
        }
    }
}