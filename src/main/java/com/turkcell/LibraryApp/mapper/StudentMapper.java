package com.turkcell.LibraryApp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.dto.request.StudentRequestDto;
import com.turkcell.LibraryApp.dto.response.MemberResponse;
import com.turkcell.LibraryApp.dto.response.StudentResponseDto;
import com.turkcell.LibraryApp.entity.Student;

@Component
public class StudentMapper
{
    public List<StudentResponseDto> toStudentResponseDtoList(List<Student> studentList) {
        return studentList.stream()
                .map(this::toStudentResponseDto)
                .collect(Collectors.toList());
    }
    
    public StudentResponseDto toStudentResponseDto(Student student) {
        if (student == null) return null;
        
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setLastname(student.getLastname());
        dto.setEmail(student.getEmail());
        dto.setStudentNumber(student.getStudentNumber());
        dto.setPhone(student.getPhone());
        // Note: Department details would need to be mapped separately
        return dto;
    }
    
    public Student toStudent(StudentRequestDto studentRequestDto) {
        if (studentRequestDto == null) return null;
        
        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setLastname(studentRequestDto.getLastname());
        student.setEmail(studentRequestDto.getEmail());
        student.setStudentNumber(studentRequestDto.getStudentNumber());
        student.setPhone(studentRequestDto.getPhone());
        student.setPassword(studentRequestDto.getPassword());
        // Note: Department would need to be set separately
        return student;
    }
    
    public MemberResponse toMemberResponse(Student student) {
        if (student == null) return null;
        
        MemberResponse response = new MemberResponse();
        response.setId(student.getId());
        response.setName(student.getName());
        response.setLastname(student.getLastname());
        response.setEmail(student.getEmail());
        response.setStudentNumber(student.getStudentNumber());
        response.setPhone(student.getPhone());
        response.setMembershipLevel(student.getMembershipLevel());
        if (student.getDepartment() != null) {
            response.setDepartmentName(student.getDepartment().getName());
        }
        return response;
    }
    
    public List<MemberResponse> toMemberResponseDtoList(List<Student> studentList) {
        return studentList.stream()
                .map(this::toMemberResponse)
                .collect(Collectors.toList());
    }
}
