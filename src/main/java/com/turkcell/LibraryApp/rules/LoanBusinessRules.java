package com.turkcell.LibraryApp.rules;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;
import com.turkcell.LibraryApp.entity.enums.LoanStatus;
import com.turkcell.LibraryApp.repository.StudentCopyBookLoanRepository;

@Component
public class LoanBusinessRules
{
    private final StudentCopyBookLoanRepository loanRepository;

    public LoanBusinessRules(StudentCopyBookLoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public StudentCopyBookLoan loanShouldExistWithGivenId(Long id) {
        return loanRepository
                .findById(id)
                .orElseThrow(() -> new BusinessException("Loan with id " + id + " not found"));
    }

    public void loanShouldBeOpen(StudentCopyBookLoan loan) {
        if (loan.getStatus() != LoanStatus.OPEN) {
            throw new BusinessException("Only open loans can be returned");
        }
    }

    public void loanShouldNotBeReturned(StudentCopyBookLoan loan) {
        if (loan.getIsReturned()) {
            throw new BusinessException("Loan has already been returned");
        }
    }

    public void copyBookShouldBeAvailable(Long copyId) {
        boolean isAvailable = loanRepository.existsByCopyBookIdAndIsReturnedFalse(copyId);
        if (isAvailable) {
            throw new BusinessException("Copy book is not available for loan");
        }
    }

    public LocalDateTime calculateDueDate(LocalDateTime loanDate, int loanDays) {
        return loanDate.plusDays(loanDays);
    }

    public boolean isLoanOverdue(StudentCopyBookLoan loan) {
        return LocalDateTime.now().isAfter(loan.getDueDate()) && !loan.getIsReturned();
    }

    public long calculateOverdueDays(StudentCopyBookLoan loan) {
        if (!isLoanOverdue(loan)) {
            return 0;
        }
        return java.time.Duration.between(loan.getDueDate(), LocalDateTime.now()).toDays();
    }

    public double calculateLateFine(StudentCopyBookLoan loan, double dailyRate) {
        long overdueDays = calculateOverdueDays(loan);
        return overdueDays * dailyRate;
    }
}