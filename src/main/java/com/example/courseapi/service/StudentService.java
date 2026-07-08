package com.example.courseapi.service;

import com.example.courseapi.dto.StudentCreateRequest;
import com.example.courseapi.exception.ResourceNotFoundException;
import com.example.courseapi.model.Student;
import com.example.courseapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy sinh viên với id = " + id));
    }

    public Student createStudent(StudentCreateRequest req) {
        Student student = new Student(req.getName(), req.getEmail());
        return studentRepository.save(student);
    }
}
