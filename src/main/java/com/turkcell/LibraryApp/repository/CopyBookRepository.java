package com.turkcell.LibraryApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.CopyBook;

@Repository
public interface CopyBookRepository extends JpaRepository<CopyBook, Long> {
    List<CopyBook> findByBookId(Long bookId);
}
