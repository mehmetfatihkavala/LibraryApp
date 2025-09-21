package com.turkcell.LibraryApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turkcell.LibraryApp.dto.request.LoanRequestDto;
import com.turkcell.LibraryApp.dto.response.LoanResponseDto;
import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;
import com.turkcell.LibraryApp.service.LoanService;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private LoanService loanService;

    @PostMapping
    public ResponseEntity<LoanResponseDto> borrow(@RequestBody LoanRequestDto loanRequest) {
        try {
            // Create loan entity from DTO
            StudentCopyBookLoan loan = new StudentCopyBookLoan();
            // Note: Student and CopyBook entities need to be loaded from IDs
            // This is a simplified version - proper implementation would load entities
            StudentCopyBookLoan createdLoan = loanService.createLoan(loan);
            
            // TODO: Entity'den DTO'ya dönüşüm yapılacak (Mapper ile)
            LoanResponseDto response = new LoanResponseDto();
            response.setId(createdLoan.getId());
            response.setLoanDate(createdLoan.getLoanDate());
            response.setReturnDate(createdLoan.getReturnDate());
            response.setIsReturned(createdLoan.getIsReturned());
            // Student ve Book bilgilerini almak gerekiyor
            
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/me/{studentId}")
    public List<StudentCopyBookLoan> getMyLoans(@PathVariable Long studentId) {
        return loanService.findLoansByMemberId(studentId);
    }

    @PostMapping("/{loanId}/return")
    public ResponseEntity<LoanResponseDto> returnBook(@PathVariable Long loanId) {
        try {
            StudentCopyBookLoan loan = loanService.getLoanById(loanId);
            loan = loanService.returnLoan(loan);
            
            // TODO: Entity'den DTO'ya dönüşüm yapılacak (Mapper ile)
            LoanResponseDto response = new LoanResponseDto();
            response.setId(loan.getId());
            response.setLoanDate(loan.getLoanDate());
            response.setReturnDate(loan.getReturnDate());
            response.setIsReturned(loan.getIsReturned());
            // Student ve Book bilgilerini almak gerekiyor
            
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
