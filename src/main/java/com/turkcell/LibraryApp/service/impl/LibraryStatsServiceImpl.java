package com.turkcell.LibraryApp.service.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.repository.BookRepository;
import com.turkcell.LibraryApp.repository.FineRepository;
import com.turkcell.LibraryApp.repository.StudentCopyBookLoanRepository;
import com.turkcell.LibraryApp.repository.StudentRepository;
import com.turkcell.LibraryApp.service.LibraryStatsService;

@Service
public class LibraryStatsServiceImpl implements LibraryStatsService {

    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private StudentCopyBookLoanRepository loanRepository;
    
    @Autowired
    private FineRepository fineRepository;

    @Override
    public Map<String, Object> getLibraryStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBooks", getTotalBooks());
        stats.put("totalStudents", getTotalStudents());
        stats.put("totalLoans", getTotalLoans());
        stats.put("totalFines", getTotalFines());
        stats.put("unpaidFines", getUnpaidFines());
        stats.put("activeLoans", getActiveLoans());
        stats.put("overdueLoans", getOverdueLoans());
        return stats;
    }

    @Override
    public long getTotalBooks() {
        return bookRepository.count();
    }

    @Override
    public long getTotalStudents() {
        return studentRepository.count();
    }

    @Override
    public long getTotalLoans() {
        return loanRepository.count();
    }

    @Override
    public long getTotalFines() {
        return fineRepository.count();
    }

    @Override
    public long getUnpaidFines() {
        return fineRepository.countByIsPaidFalse();
    }

    @Override
    public long getActiveLoans() {
        return loanRepository.findByIsReturnedFalse().size();
    }

    @Override
    public long getOverdueLoans() {
        // Bu metod daha sonra tarih kontrolü ile geliştirilebilir
        return loanRepository.findByIsReturnedFalse().size();
    }
}
