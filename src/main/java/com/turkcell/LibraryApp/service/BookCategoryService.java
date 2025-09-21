package com.turkcell.LibraryApp.service;

import java.util.List;
import java.util.Optional;

import com.turkcell.LibraryApp.entity.BookCategory;

public interface BookCategoryService {
    List<BookCategory> getAllCategories();
    Optional<BookCategory> getCategoryById(Long id);
    BookCategory createCategory(BookCategory category);
    BookCategory updateCategory(Long id, BookCategory categoryDetails);
    void deleteCategory(Long id);
    boolean existsById(Long id);
}
