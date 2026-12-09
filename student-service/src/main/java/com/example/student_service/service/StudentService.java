package com.example.student_service.service;

import com.example.student_service.exception.StudentNotFoundException;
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
    private StudentRepo  studentRepo;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student addNewStudent(Student student) {
        //Department ID validation will be done later
        return studentRepo.save(student);
    }

    public Student getStudentById(Integer id) {
        Optional<Student> student = studentRepo.findById(id);
        if(student.isEmpty()){
            throw  new StudentNotFoundException("No Student Exists With ID : " + id);
        }
        return student.get();
    }
}
