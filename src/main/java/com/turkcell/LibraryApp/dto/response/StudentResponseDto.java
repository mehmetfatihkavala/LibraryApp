package com.turkcell.LibraryApp.dto.response;

public class StudentResponseDto {
    
    private Long id;
    private String name;
    private String lastname;
    private String departmentName;
    private String studentNumber;
    private String email;
    private String phone;
    
    // Constructors
    public StudentResponseDto() {}
    
    public StudentResponseDto(Long id, String name, String lastname, String departmentName, 
                            String studentNumber, String email, String phone) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.departmentName = departmentName;
        this.studentNumber = studentNumber;
        this.email = email;
        this.phone = phone;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getLastname() {
        return lastname;
    }
    
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    public String getStudentNumber() {
        return studentNumber;
    }
    
    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
