package com.turkcell.LibraryApp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turkcell.LibraryApp.entity.Fine;
import com.turkcell.LibraryApp.entity.Student;
import com.turkcell.LibraryApp.entity.StudentCopyBookLoan;
import com.turkcell.LibraryApp.service.FineService;
import com.turkcell.LibraryApp.service.LibraryStatsService;
import com.turkcell.LibraryApp.service.LoanService;
import com.turkcell.LibraryApp.service.StudentService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private LoanService loanService;
    
    @Autowired
    private FineService fineService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private LibraryStatsService libraryStatsService;

    @GetMapping("/borrows")
    public List<StudentCopyBookLoan> getAllBorrows() {
        return loanService.getAllLoans();
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return libraryStatsService.getLibraryStatistics();
    }
    
    @GetMapping("/fines")
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }
    
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}
