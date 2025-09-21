package com.turkcell.LibraryApp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.dto.request.BookCreateRequest;
import com.turkcell.LibraryApp.dto.request.BookRequestDto;
import com.turkcell.LibraryApp.dto.response.BookResponseDto;
import com.turkcell.LibraryApp.entity.Book;

@Component
public class BookMapper
{
    public List<BookResponseDto> toBookResponseDtoList(List<Book> bookList) {
        return bookList.stream()
                .map(this::toBookResponseDto)
                .collect(Collectors.toList());
    }
    
    public BookResponseDto toBookResponseDto(Book book) {
        if (book == null) return null;
        
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setPublicationDate(book.getPublicationDate());
        // Note: Author and Category details would need to be mapped separately
        return dto;
    }
    
    public Book toBook(BookRequestDto bookRequestDto) {
        if (bookRequestDto == null) return null;
        
        Book book = new Book();
        book.setTitle(bookRequestDto.getTitle());
        book.setPublicationDate(bookRequestDto.getPublicationDate());
        // Note: Author and Category would need to be set separately
        return book;
    }
    
    public Book toBook(BookCreateRequest bookCreateRequest) {
        if (bookCreateRequest == null) return null;
        
        Book book = new Book();
        book.setTitle(bookCreateRequest.getTitle());
        book.setIsbn(bookCreateRequest.getIsbn());
        book.setPublicationDate(bookCreateRequest.getPublicationDate());
        book.setTotalCopies(bookCreateRequest.getTotalCopies());
        book.setAvailableCopies(bookCreateRequest.getAvailableCopies());
        book.setStatus(bookCreateRequest.getStatus());
        // Note: Author and Category would need to be set separately
        return book;
    }
}
