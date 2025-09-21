package com.turkcell.LibraryApp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turkcell.LibraryApp.dto.request.StudentRequestDto;
import com.turkcell.LibraryApp.dto.response.StudentResponseDto;
import com.turkcell.LibraryApp.entity.Student;
import com.turkcell.LibraryApp.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> addStudent(@RequestBody StudentRequestDto studentRequest) {
        try {
            // TODO: DTO'dan Entity'ye dönüşüm yapılacak (Mapper ile)
            Student student = new Student();
            student.setName(studentRequest.getName());
            student.setLastname(studentRequest.getLastname());
            student.setPassword(studentRequest.getPassword());
            student.setStudentNumber(studentRequest.getStudentNumber());
            student.setEmail(studentRequest.getEmail());
            student.setPhone(studentRequest.getPhone());
            // Department ID'den entity'yi bulup set etmek gerekiyor
            
            Student createdStudent = studentService.createStudent(student);
            
            // TODO: Entity'den DTO'ya dönüşüm yapılacak (Mapper ile)
            StudentResponseDto response = new StudentResponseDto();
            response.setId(createdStudent.getId());
            response.setName(createdStudent.getName());
            response.setLastname(createdStudent.getLastname());
            response.setStudentNumber(createdStudent.getStudentNumber());
            response.setEmail(createdStudent.getEmail());
            response.setPhone(createdStudent.getPhone());
            // Department name'i almak gerekiyor
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@PathVariable Long id, @RequestBody StudentRequestDto studentRequest) {
        try {
            // TODO: DTO'dan Entity'ye dönüşüm yapılacak (Mapper ile)
            Student student = new Student();
            student.setName(studentRequest.getName());
            student.setLastname(studentRequest.getLastname());
            student.setPassword(studentRequest.getPassword());
            student.setStudentNumber(studentRequest.getStudentNumber());
            student.setEmail(studentRequest.getEmail());
            student.setPhone(studentRequest.getPhone());
            
            Student updatedStudent = studentService.updateStudent(id, student);
            
            // TODO: Entity'den DTO'ya dönüşüm yapılacak (Mapper ile)
            StudentResponseDto response = new StudentResponseDto();
            response.setId(updatedStudent.getId());
            response.setName(updatedStudent.getName());
            response.setLastname(updatedStudent.getLastname());
            response.setStudentNumber(updatedStudent.getStudentNumber());
            response.setEmail(updatedStudent.getEmail());
            response.setPhone(updatedStudent.getPhone());
            
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
