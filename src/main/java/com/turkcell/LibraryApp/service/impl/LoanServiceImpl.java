package com.turkcell.LibraryApp.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;
import com.turkcell.LibraryApp.repository.CopyBookRepository;
import com.turkcell.LibraryApp.repository.StudentCopyBookLoanRepository;
import com.turkcell.LibraryApp.repository.StudentRepository;
import com.turkcell.LibraryApp.service.LoanService;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private StudentCopyBookLoanRepository loanRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CopyBookRepository copyBookRepository;

    @Override
    public List<StudentCopyBookLoan> getAllLoans() {
        return loanRepository.findAll();
    }

    @Override
    public StudentCopyBookLoan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + id));
    }

    @Override
    public StudentCopyBookLoan createLoan(StudentCopyBookLoan loan) {
        return loanRepository.save(loan);
    }

    @Override
    public StudentCopyBookLoan updateLoan(Long id, StudentCopyBookLoan loanDetails) {
        StudentCopyBookLoan existingLoan = getLoanById(id);
        existingLoan.setReturnDate(loanDetails.getReturnDate());
        existingLoan.setIsReturned(loanDetails.getIsReturned());
        return loanRepository.save(existingLoan);
    }

    @Override
    public StudentCopyBookLoan returnLoan(StudentCopyBookLoan loan) {
        loan.setReturnDate(LocalDateTime.now());
        loan.setIsReturned(true);
        return loanRepository.save(loan);
    }

    @Override
    public void deleteLoan(Long id) {
        if (loanRepository.existsById(id)) {
            loanRepository.deleteById(id);
        } else {
            throw new RuntimeException("Loan not found with id: " + id);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return loanRepository.existsById(id);
    }

    @Override
    public List<StudentCopyBookLoan> findLoansByMemberId(Long memberId) {
        return loanRepository.findByStudentId(memberId);
    }

    @Override
    public List<StudentCopyBookLoan> findLoansByMemberIdAndStatus(Long memberId, String status) {
        // This would need to be implemented based on loan status
        return loanRepository.findByStudentId(memberId);
    }

    @Override
    public List<StudentCopyBookLoan> findOverdueLoans() {
        return loanRepository.findOverdueLoans(LocalDateTime.now().toLocalDate());
    }

    @Override
    public List<StudentCopyBookLoan> findLoansByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return loanRepository.findLoansByDateRange(startDate.toLocalDate(), endDate.toLocalDate());
    }
}
