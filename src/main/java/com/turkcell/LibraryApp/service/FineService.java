package com.turkcell.LibraryApp.service;

import com.turkcell.LibraryApp.entity.Fine;
import java.util.List;

public interface FineService {
    List<Fine> getAllFines();
    Fine findById(Long id);
    Fine createFine(Fine fine);
    Fine updateFine(Fine fine);
    void deleteFine(Long id);
    boolean existsById(Long id);
    
    // New methods for fine management
    List<Fine> findFinesByMemberId(Long memberId);
    List<Fine> findUnpaidFinesByMemberId(Long memberId);
    List<Fine> findFinesByLoanId(Long loanId);
    void createLateFine(Long loanId, double dailyRate);
    void createLostFine(Long loanId, double bookPrice);
    void createDamageFine(Long loanId, double damageCost);
}