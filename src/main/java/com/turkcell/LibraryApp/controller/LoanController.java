package com.turkcell.LibraryApp.controller;

import com.turkcell.LibraryApp.dto.request.LoanCreateRequest;
import com.turkcell.LibraryApp.dto.request.LoanReturnRequest;
import com.turkcell.LibraryApp.dto.response.LoanResponseDto;
import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;
import com.turkcell.LibraryApp.mapper.LoanMapper;
import com.turkcell.LibraryApp.rules.LoanBusinessRules;
import com.turkcell.LibraryApp.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;
    
    @Autowired
    private LoanMapper loanMapper;
    
    @Autowired
    private LoanBusinessRules loanBusinessRules;

    @PostMapping
    public ResponseEntity<LoanResponseDto> createLoan(@Valid @RequestBody LoanCreateRequest request) {
        // Business rules validation
        StudentCopyBookLoan loan = new StudentCopyBookLoan();
        loan.setLoanDate(request.getLoanDate() != null ? request.getLoanDate() : LocalDateTime.now());
        loan.setDueDate(request.getDueDate() != null ? request.getDueDate() : 
                       loanBusinessRules.calculateDueDate(loan.getLoanDate(), 14)); // Default 14 days
        
        StudentCopyBookLoan createdLoan = loanService.createLoan(loan);
        LoanResponseDto response = loanMapper.toLoanResponseDto(createdLoan);
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/return")
    public ResponseEntity<LoanResponseDto> returnLoan(@Valid @RequestBody LoanReturnRequest request) {
        StudentCopyBookLoan loan = loanBusinessRules.loanShouldExistWithGivenId(request.getLoanId());
        loanBusinessRules.loanShouldBeOpen(loan);
        loanBusinessRules.loanShouldNotBeReturned(loan);
        
        loan.setReturnDate(request.getReturnDate() != null ? request.getReturnDate() : LocalDateTime.now());
        loan.setIsReturned(true);
        
        StudentCopyBookLoan returnedLoan = loanService.returnLoan(loan);
        LoanResponseDto response = loanMapper.toLoanResponseDto(returnedLoan);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/members/{memberId}")
    public ResponseEntity<List<LoanResponseDto>> getMemberLoans(
            @PathVariable Long memberId,
            @RequestParam(required = false) String status) {
        
        List<StudentCopyBookLoan> loans;
        if (status != null) {
            loans = loanService.findLoansByMemberIdAndStatus(memberId, status);
        } else {
            loans = loanService.findLoansByMemberId(memberId);
        }
        
        List<LoanResponseDto> responses = loanMapper.toLoanResponseDtoList(loans);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDto> getLoanById(@PathVariable Long id) {
        StudentCopyBookLoan loan = loanBusinessRules.loanShouldExistWithGivenId(id);
        LoanResponseDto response = loanMapper.toLoanResponseDto(loan);
        return ResponseEntity.ok(response);
    }
}
