package com.turkcell.LibraryApp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;

@Repository
public interface StudentCopyBookLoanRepository extends JpaRepository<StudentCopyBookLoan, Long> {
    List<StudentCopyBookLoan> findByStudentId(Long studentId);
    List<StudentCopyBookLoan> findByIsReturnedFalse();
    boolean existsByCopyBookIdAndIsReturnedFalse(Long copyBookId);
    
    // Custom query: Count active loans for a student
    @Query("SELECT COUNT(l) FROM StudentCopyBookLoan l WHERE l.student.id = :studentId AND l.isReturned = false")
    long countByStudentIdAndIsReturnedFalse(@Param("studentId") Long studentId);
    
    
    // Custom query: Find overdue loans
    @Query("SELECT l FROM StudentCopyBookLoan l WHERE l.isReturned = false AND l.returnDate < :currentDate")
    List<StudentCopyBookLoan> findOverdueLoans(@Param("currentDate") LocalDate currentDate);
    
    // Custom query: Find loans by date range
    @Query("SELECT l FROM StudentCopyBookLoan l WHERE l.loanDate BETWEEN :startDate AND :endDate")
    List<StudentCopyBookLoan> findLoansByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
