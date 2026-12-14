package com.example.student_service.service;

import com.example.student_service.dto.DepartmentDTO;
import com.example.student_service.dto.StudentDTO;
import com.example.student_service.exception.StudentNotFoundException;
import com.example.student_service.feign.DepartmentClient;
import com.example.student_service.model.Student;
import com.example.student_service.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private DepartmentClient departmentClient;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student addNewStudent(Student student) {
        Integer departmentId = student.getDepartmentId();
        departmentClient.getDepartmentById(departmentId); //Feign Client Call

        return studentRepo.save(student);
    }

    public Student getStudentById(Integer id) {
        Optional<Student> student = studentRepo.findById(id);
        if (student.isEmpty()) {
            throw new StudentNotFoundException("No Student Exists With ID : " + id);
        }
        return student.get();
    }

    public StudentDTO getStudentDetailsById(Integer id) {
        Student student = getStudentById(id);      //studentrepo.findById();
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setStudentId(id);
        studentDTO.setStudentName(student.getName());
        studentDTO.setEmail(student.getEmail());

        Integer departmentId = student.getDepartmentId();
        DepartmentDTO departmentDTO =  departmentClient.getDepartmentById(departmentId).getBody();   //Feign Client Call

        studentDTO.setDepartmentDTO(departmentDTO);
        return studentDTO;
    }
}
