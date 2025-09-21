package com.turkcell.LibraryApp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class BookRequestDto {
    
    @NotBlank(message = "Book title is required")
    @Size(min = 2, max = 200, message = "Book title must be between 2 and 200 characters")
    private String title;
    
    @NotNull(message = "Author ID is required")
    private Long authorId;
    
    @NotNull(message = "Category ID is required")
    private Long categoryId;
    
    private LocalDate publicationDate;
    
    // Constructors
    public BookRequestDto() {}
    
    public BookRequestDto(String title, Long authorId, Long categoryId, LocalDate publicationDate) {
        this.title = title;
        this.authorId = authorId;
        this.categoryId = categoryId;
        this.publicationDate = publicationDate;
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public Long getAuthorId() {
        return authorId;
    }
    
    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
    
    public Long getCategoryId() {
        return categoryId;
    }
    
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
    
    public LocalDate getPublicationDate() {
        return publicationDate;
    }
    
    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}