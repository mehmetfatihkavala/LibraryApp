package com.turkcell.LibraryApp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.dto.request.LoanRequestDto;
import com.turkcell.LibraryApp.dto.response.LoanResponseDto;
import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;

@Component
public class LoanMapper
{
    public List<LoanResponseDto> toLoanResponseDtoList(List<StudentCopyBookLoan> loanList) {
        return loanList.stream()
                .map(this::toLoanResponseDto)
                .collect(Collectors.toList());
    }
    
    public LoanResponseDto toLoanResponseDto(StudentCopyBookLoan loan) {
        if (loan == null) return null;
        
        LoanResponseDto dto = new LoanResponseDto();
        dto.setId(loan.getId());
        dto.setLoanDate(loan.getLoanDate());
        dto.setReturnDate(loan.getReturnDate());
        dto.setIsReturned(loan.getIsReturned());
        // Note: Student and CopyBook details would need to be mapped separately
        return dto;
    }
    
    public StudentCopyBookLoan toLoan(LoanRequestDto loanRequestDto) {
        if (loanRequestDto == null) return null;
        
        StudentCopyBookLoan loan = new StudentCopyBookLoan();
        loan.setLoanDate(loanRequestDto.getLoanDate());
        loan.setReturnDate(loanRequestDto.getReturnDate());
        loan.setIsReturned(loanRequestDto.getIsReturned());
        // Note: Student and CopyBook would need to be set separately
        return loan;
    }
}
