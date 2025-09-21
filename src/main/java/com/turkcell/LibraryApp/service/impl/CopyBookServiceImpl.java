package com.turkcell.LibraryApp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.CopyBook;
import com.turkcell.LibraryApp.repository.CopyBookRepository;
import com.turkcell.LibraryApp.service.CopyBookService;

@Service
public class CopyBookServiceImpl implements CopyBookService {

    @Autowired
    private CopyBookRepository copyBookRepository;

    @Override
    public List<CopyBook> getAllCopyBooks() {
        return copyBookRepository.findAll();
    }

    @Override
    public Optional<CopyBook> getCopyBookById(Long id) {
        return copyBookRepository.findById(id);
    }

    @Override
    public CopyBook createCopyBook(CopyBook copyBook) {
        return copyBookRepository.save(copyBook);
    }

    @Override
    public CopyBook updateCopyBook(Long id, CopyBook copyBookDetails) {
        Optional<CopyBook> optionalCopyBook = copyBookRepository.findById(id);
        if (optionalCopyBook.isPresent()) {
            CopyBook copyBook = optionalCopyBook.get();
            copyBook.setBook(copyBookDetails.getBook());
            return copyBookRepository.save(copyBook);
        }
        throw new RuntimeException("CopyBook not found with id: " + id);
    }

    @Override
    public void deleteCopyBook(Long id) {
        if (copyBookRepository.existsById(id)) {
            copyBookRepository.deleteById(id);
        } else {
            throw new RuntimeException("CopyBook not found with id: " + id);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return copyBookRepository.existsById(id);
    }

    @Override
    public List<CopyBook> getCopyBooksByBookId(Long bookId) {
        return copyBookRepository.findByBookId(bookId);
    }

    @Override
    public boolean isCopyBookAvailable(Long copyBookId) {
        // Bu metod daha sonra loan service ile entegre edilebilir
        // Şu an için basit bir implementasyon
        return copyBookRepository.existsById(copyBookId);
    }
}
