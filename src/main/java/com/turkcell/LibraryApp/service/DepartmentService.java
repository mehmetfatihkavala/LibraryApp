package com.turkcell.LibraryApp.service;

import java.util.List;
import java.util.Optional;

import com.turkcell.LibraryApp.entity.Department;

public interface DepartmentService {
    List<Department> getAllDepartments();
    Optional<Department> getDepartmentById(Long id);
    Department createDepartment(Department department);
    Department updateDepartment(Long id, Department departmentDetails);
    void deleteDepartment(Long id);
    boolean existsById(Long id);
}
