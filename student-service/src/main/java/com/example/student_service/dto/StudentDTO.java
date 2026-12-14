package com.example.student_service.dto;

import lombok.Data;

@Data
public class StudentDTO {
    private Integer studentId;
    private String studentName;
    private String email;
    private DepartmentDTO departmentDTO;
}
