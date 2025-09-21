package com.turkcell.LibraryApp.service;

import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;
import java.util.List;

public interface LoanService {
    List<StudentCopyBookLoan> getAllLoans();
    StudentCopyBookLoan getLoanById(Long id);
    StudentCopyBookLoan createLoan(StudentCopyBookLoan loan);
    StudentCopyBookLoan updateLoan(Long id, StudentCopyBookLoan loanDetails);
    StudentCopyBookLoan returnLoan(StudentCopyBookLoan loan);
    void deleteLoan(Long id);
    boolean existsById(Long id);
    
    // New methods for loan management
    List<StudentCopyBookLoan> findLoansByMemberId(Long memberId);
    List<StudentCopyBookLoan> findLoansByMemberIdAndStatus(Long memberId, String status);
    List<StudentCopyBookLoan> findOverdueLoans();
    List<StudentCopyBookLoan> findLoansByDateRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate);
}