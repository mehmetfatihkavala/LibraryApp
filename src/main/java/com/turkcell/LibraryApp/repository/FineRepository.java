package com.turkcell.LibraryApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.Fine;

@Repository
public interface FineRepository extends JpaRepository<Fine, Long> {
    long countByIsPaidFalse();
    List<Fine> findByStudentId(Long studentId);
    List<Fine> findByIsPaidFalse();
    List<Fine> findByIsPaidTrue();
    List<Fine> findByStudentIdAndIsPaidFalse(Long studentId);
    List<Fine> findByLoan_Id(Long loanId);
}
