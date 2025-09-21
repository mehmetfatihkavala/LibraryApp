package com.turkcell.LibraryApp.service;

import java.util.Map;

public interface LibraryStatsService {
    Map<String, Object> getLibraryStatistics();
    long getTotalBooks();
    long getTotalStudents();
    long getTotalLoans();
    long getTotalFines();
    long getUnpaidFines();
    long getActiveLoans();
    long getOverdueLoans();
}
