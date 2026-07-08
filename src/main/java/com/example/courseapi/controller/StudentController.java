package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.dto.StudentCreateRequest;
import com.example.courseapi.model.Student;
import com.example.courseapi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST /students
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createStudent(@RequestBody StudentCreateRequest req) {
        Student created = studentService.createStudent(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Tạo sinh viên thành công (id = " + created.getId() + ")")
        );
    }
}
