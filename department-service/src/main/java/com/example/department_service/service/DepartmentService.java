package com.example.department_service.service;

import com.example.department_service.exception.DepartmentNotFoundException;
import com.example.department_service.model.Department;
import com.example.department_service.repo.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    @Autowired
    DepartmentRepo departmentRepo;

    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }

    public Department getDepartmentById(Integer id) {
        Optional<Department> department = departmentRepo.findById(id);
        if(department.isEmpty()){
            throw new DepartmentNotFoundException("Department Not Found With ID: " + id);
        }
        return department.get();
        // No Exception --> Service --> Controller --> Client
        // Exception --> Service --> Exception Handler(RestControllerAdvise) --> Client
    }

    public Department addDepartment(Department department) {
        return departmentRepo.save(department);
    }
}
