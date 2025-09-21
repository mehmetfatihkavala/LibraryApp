package com.turkcell.LibraryApp.service;

import java.util.List;
import java.util.Optional;

import com.turkcell.LibraryApp.entity.CopyBook;

public interface CopyBookService {
    List<CopyBook> getAllCopyBooks();
    Optional<CopyBook> getCopyBookById(Long id);
    CopyBook createCopyBook(CopyBook copyBook);
    CopyBook updateCopyBook(Long id, CopyBook copyBookDetails);
    void deleteCopyBook(Long id);
    boolean existsById(Long id);
    List<CopyBook> getCopyBooksByBookId(Long bookId);
    boolean isCopyBookAvailable(Long copyBookId);
}
