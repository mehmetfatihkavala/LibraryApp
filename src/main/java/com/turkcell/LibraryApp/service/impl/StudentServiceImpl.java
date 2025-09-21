package com.turkcell.LibraryApp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turkcell.LibraryApp.entity.Student;
import com.turkcell.LibraryApp.repository.StudentRepository;
import com.turkcell.LibraryApp.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(studentDetails.getName());
            student.setLastname(studentDetails.getLastname());
            student.setDepartment(studentDetails.getDepartment());
            student.setPassword(studentDetails.getPassword());
            student.setStudentNumber(studentDetails.getStudentNumber());
            student.setEmail(studentDetails.getEmail());
            student.setPhone(studentDetails.getPhone());
            return studentRepository.save(student);
        }
        throw new RuntimeException("Student not found with id: " + id);
    }

    @Override
    public void deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        } else {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }

    @Override
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    @Override
    public Optional<Student> getStudentByStudentNumber(String studentNumber) {
        return studentRepository.findByStudentNumber(studentNumber);
    }

    @Override
    public List<Student> findStudentsByStatus(String status) {
        // This would need to be implemented based on membership level
        // For now, return all students as a placeholder
        return studentRepository.findAll();
    }

    @Override
    public List<Student> findStudentsByEmail(String email) {
        return studentRepository.findByEmail(email)
                .map(List::of)
                .orElse(List.of());
    }

    @Override
    public List<Student> findStudentsByStatusAndEmail(String status, String email) {
        // This would need to be implemented based on membership level and email
        // For now, return students matching email as a placeholder
        return findStudentsByEmail(email);
    }
}
