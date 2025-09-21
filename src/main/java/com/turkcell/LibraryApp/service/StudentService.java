package com.turkcell.LibraryApp.service;

import java.util.List;
import java.util.Optional;

import com.turkcell.LibraryApp.entity.Student;

public interface StudentService {
    List<Student> getAllStudents();
    Optional<Student> getStudentById(Long id);
    Student createStudent(Student student);
    Student updateStudent(Long id, Student studentDetails);
    void deleteStudent(Long id);
    boolean existsById(Long id);
    Optional<Student> getStudentByEmail(String email);
    Optional<Student> getStudentByStudentNumber(String studentNumber);
    
    // New methods for member management
    List<Student> findStudentsByStatus(String status);
    List<Student> findStudentsByEmail(String email);
    List<Student> findStudentsByStatusAndEmail(String status, String email);
}
