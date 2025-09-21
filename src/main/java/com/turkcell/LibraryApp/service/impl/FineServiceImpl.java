package com.turkcell.LibraryApp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.Fine;
import com.turkcell.LibraryApp.repository.FineRepository;
import com.turkcell.LibraryApp.repository.StudentCopyBookLoanRepository;
import com.turkcell.LibraryApp.repository.StudentRepository;
import com.turkcell.LibraryApp.service.FineService;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private FineRepository fineRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private StudentCopyBookLoanRepository loanRepository;

    @Override
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    @Override
    public Fine findById(Long id) {
        return fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fine not found with id: " + id));
    }

    @Override
    public Fine createFine(Fine fine) {
        return fineRepository.save(fine);
    }

    @Override
    public Fine updateFine(Fine fine) {
        return fineRepository.save(fine);
    }

    @Override
    public void deleteFine(Long id) {
        if (fineRepository.existsById(id)) {
            fineRepository.deleteById(id);
        } else {
            throw new RuntimeException("Fine not found with id: " + id);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return fineRepository.existsById(id);
    }

    @Override
    public List<Fine> findFinesByMemberId(Long memberId) {
        return fineRepository.findByStudentId(memberId);
    }

    @Override
    public List<Fine> findUnpaidFinesByMemberId(Long memberId) {
        return fineRepository.findByStudentId(memberId).stream()
                .filter(fine -> !fine.getIsPaid())
                .toList();
    }

    @Override
    public List<Fine> findFinesByLoanId(Long loanId) {
        return fineRepository.findByLoan_Id(loanId);
    }

    @Override
    public void createLateFine(Long loanId, double dailyRate) {
        // Implementation for creating late fine
        // This would calculate the fine amount based on days overdue and daily rate
    }

    @Override
    public void createLostFine(Long loanId, double bookPrice) {
        // Implementation for creating lost book fine
        // This would create a fine for the book price
    }

    @Override
    public void createDamageFine(Long loanId, double damageCost) {
        // Implementation for creating damage fine
        // This would create a fine for the damage cost
    }
}
