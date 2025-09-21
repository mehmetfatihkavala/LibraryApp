package com.turkcell.LibraryApp.dto.response;

import java.time.LocalDate;

public class BookResponseDto {
    
    private Long id;
    private String title;
    private String authorName;
    private String authorLastname;
    private String categoryName;
    private LocalDate publicationDate;
    
    // Constructors
    public BookResponseDto() {}
    
    public BookResponseDto(Long id, String title, String authorName, String authorLastname, 
                          String categoryName, LocalDate publicationDate) {
        this.id = id;
        this.title = title;
        this.authorName = authorName;
        this.authorLastname = authorLastname;
        this.categoryName = categoryName;
        this.publicationDate = publicationDate;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthorName() {
        return authorName;
    }
    
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    
    public String getAuthorLastname() {
        return authorLastname;
    }
    
    public void setAuthorLastname(String authorLastname) {
        this.authorLastname = authorLastname;
    }
    
    public String getCategoryName() {
        return categoryName;
    }
    
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    
    public LocalDate getPublicationDate() {
        return publicationDate;
    }
    
    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}
