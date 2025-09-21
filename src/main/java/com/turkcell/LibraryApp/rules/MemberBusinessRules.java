package com.turkcell.LibraryApp.rules;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.entity.Student;
import com.turkcell.LibraryApp.entity.enums.MembershipLevel;
import com.turkcell.LibraryApp.repository.StudentRepository;

@Component
public class MemberBusinessRules
{
    private final StudentRepository studentRepository;

    public MemberBusinessRules(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student memberShouldExistWithGivenId(Long id) {
        return studentRepository
                .findById(id)
                .orElseThrow(() -> new BusinessException("Member with id " + id + " not found"));
    }

    public void memberShouldNotExistWithSameEmail(String email) {
        Student student = studentRepository.findByEmail(email).orElse(null);
        if (student != null) {
            throw new BusinessException("Member with email " + email + " already exists");
        }
    }

    public void memberShouldNotExistWithSameStudentNumber(String studentNumber) {
        Student student = studentRepository.findByStudentNumber(studentNumber).orElse(null);
        if (student != null) {
            throw new BusinessException("Member with student number " + studentNumber + " already exists");
        }
    }

    public void memberShouldNotBeBanned(Student member) {
        if (member.getMembershipLevel() == MembershipLevel.BANNED) {
            throw new BusinessException("Banned members cannot borrow books or make reservations");
        }
    }

    public void memberShouldNotHaveUnpaidFines(Student member) {
        boolean hasUnpaidFines = member.getFines().stream()
                .anyMatch(fine -> !fine.getIsPaid());
        if (hasUnpaidFines) {
            throw new BusinessException("Member has unpaid fines and cannot borrow books or make reservations");
        }
    }

    public void memberShouldNotExceedLoanLimit(Student member, int currentLoanCount) {
        int maxLoans = member.getMembershipLevel() == MembershipLevel.GOLD ? 5 : 3;
        if (currentLoanCount >= maxLoans) {
            throw new BusinessException("Member has reached maximum loan limit of " + maxLoans);
        }
    }

    public void memberShouldNotHaveActiveLoanForSameBook(Student member, Long bookId) {
        boolean hasActiveLoan = member.getLoans().stream()
                .anyMatch(loan -> !loan.getIsReturned() && 
                         loan.getCopyBook().getBook().getId().equals(bookId));
        if (hasActiveLoan) {
            throw new BusinessException("Member already has an active loan for this book");
        }
    }

    public void memberShouldNotHaveActiveReservationForSameBook(Student member, Long bookId) {
        boolean hasActiveReservation = member.getReservations().stream()
                .anyMatch(reservation -> reservation.getStatus().name().equals("ACTIVE") && 
                         reservation.getCopyBook().getBook().getId().equals(bookId));
        if (hasActiveReservation) {
            throw new BusinessException("Member already has an active reservation for this book");
        }
    }
}