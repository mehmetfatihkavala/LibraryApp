package com.turkcell.LibraryApp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.turkcell.LibraryApp.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    Optional<Student> findByStudentNumber(String studentNumber);
    
    // Custom query: Find students by department
    @Query("SELECT s FROM Student s WHERE s.department.id = :departmentId")
    List<Student> findStudentsByDepartment(@Param("departmentId") Long departmentId);
    
    // Custom query: Find students with active loans
    @Query("SELECT DISTINCT s FROM Student s JOIN s.loans l WHERE l.isReturned = false")
    List<Student> findStudentsWithActiveLoans();
    
    // Custom query: Find students by name containing text (case insensitive)
    @Query("SELECT s FROM Student s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(s.lastname) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Student> findStudentsByNameContaining(@Param("name") String name);
    
    // Custom query: Find students with unpaid fines
    @Query("SELECT DISTINCT s FROM Student s JOIN s.fines f WHERE f.isPaid = false")
    List<Student> findStudentsWithUnpaidFines();
}
