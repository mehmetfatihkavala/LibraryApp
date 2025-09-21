package com.turkcell.LibraryApp.controller;

import com.turkcell.LibraryApp.dto.request.MemberCreateRequest;
import com.turkcell.LibraryApp.dto.response.MemberResponse;
import com.turkcell.LibraryApp.entity.Student;
import com.turkcell.LibraryApp.entity.enums.MembershipLevel;
import com.turkcell.LibraryApp.mapper.StudentMapper;
import com.turkcell.LibraryApp.rules.MemberBusinessRules;
import com.turkcell.LibraryApp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private StudentService studentService;
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private MemberBusinessRules memberBusinessRules;

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(@Valid @RequestBody MemberCreateRequest request) {
        // Business rules validation
        memberBusinessRules.memberShouldNotExistWithSameEmail(request.getEmail());
        memberBusinessRules.memberShouldNotExistWithSameStudentNumber(request.getStudentNumber());
        
        Student student = new Student();
        student.setName(request.getName());
        student.setLastname(request.getLastname());
        student.setEmail(request.getEmail());
        student.setStudentNumber(request.getStudentNumber());
        student.setPhone(request.getPhone());
        student.setPassword(request.getPassword());
        student.setMembershipLevel(request.getMembershipLevel());
        Student createdStudent = studentService.createStudent(student);
        MemberResponse response = studentMapper.toMemberResponse(createdStudent);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMemberById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.map(s -> ResponseEntity.ok(studentMapper.toMemberResponse(s)))
                    .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getMembers(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String email) {
        
        List<Student> students;
        if (status != null && email != null) {
            students = studentService.findStudentsByStatusAndEmail(status, email);
        } else if (status != null) {
            students = studentService.findStudentsByStatus(status);
        } else if (email != null) {
            students = studentService.findStudentsByEmail(email);
        } else {
            students = studentService.getAllStudents();
        }
        
        List<MemberResponse> responses = studentMapper.toMemberResponseDtoList(students);
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MemberResponse> updateMemberStatus(
            @PathVariable Long id, 
            @RequestParam String value) {
        
        Student student = memberBusinessRules.memberShouldExistWithGivenId(id);
        student.setMembershipLevel(MembershipLevel.valueOf(value.toUpperCase()));
        Student updatedStudent = studentService.updateStudent(id, student);
        MemberResponse response = studentMapper.toMemberResponse(updatedStudent);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/fines")
    public ResponseEntity<String> getMemberFines(
            @PathVariable Long id,
            @RequestParam(required = false) Boolean isPaid) {
        
        memberBusinessRules.memberShouldExistWithGivenId(id);
        // Implementation for getting fines would go here
        return ResponseEntity.ok("Fines for member " + id);
    }
}
