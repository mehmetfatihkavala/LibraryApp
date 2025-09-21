package com.turkcell.LibraryApp.rules;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.core.exception.type.BusinessException;
import com.turkcell.LibraryApp.entity.Student;
import com.turkcell.LibraryApp.repository.StudentRepository;

@Component
public class StudentBusinessRules
{
    private final StudentRepository studentRepository;

    public StudentBusinessRules(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student studentShouldExistWithGivenId(Long id) {
        return studentRepository
                .findById(id)
                .orElseThrow(() -> new BusinessException("Student with id " + id + " not found"));
    }

    public void studentShouldNotExistWithSameEmail(String email) {
        Student student = studentRepository.findByEmail(email).orElse(null);
        if (student != null) {
            throw new BusinessException("Student with email " + email + " already exists");
        }
    }

    public void studentShouldNotExistWithSameStudentNumber(String studentNumber) {
        Student student = studentRepository.findByStudentNumber(studentNumber).orElse(null);
        if (student != null) {
            throw new BusinessException("Student with student number " + studentNumber + " already exists");
        }
    }
}
