package com.turkcell.LibraryApp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.BookCategory;
import com.turkcell.LibraryApp.repository.BookCategoryRepository;
import com.turkcell.LibraryApp.service.BookCategoryService;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepository categoryRepository;

    @Override
    public List<BookCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Optional<BookCategory> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public BookCategory createCategory(BookCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public BookCategory updateCategory(Long id, BookCategory categoryDetails) {
        Optional<BookCategory> optionalCategory = categoryRepository.findById(id);
        if (optionalCategory.isPresent()) {
            BookCategory category = optionalCategory.get();
            category.setName(categoryDetails.getName());
            return categoryRepository.save(category);
        }
        throw new RuntimeException("Category not found with id: " + id);
    }

    @Override
    public void deleteCategory(Long id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
        } else {
            throw new RuntimeException("Category not found with id: " + id);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return categoryRepository.existsById(id);
    }
}
