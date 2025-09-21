package com.turkcell.LibraryApp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    
    // Custom query: Find author by name and lastname
    @Query("SELECT a FROM Author a WHERE a.name = :name AND a.lastname = :lastname")
    Optional<Author> findByNameAndLastname(@Param("name") String name, @Param("lastname") String lastname);
    
    // Custom query: Find authors with more than specified number of books
    @Query("SELECT a FROM Author a WHERE SIZE(a.books) > :bookCount")
    List<Author> findAuthorsWithMoreThanBooks(@Param("bookCount") int bookCount);
    
    // Custom query: Find authors by partial name match
    @Query("SELECT a FROM Author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(a.lastname) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Author> findAuthorsByNameContaining(@Param("name") String name);
}
