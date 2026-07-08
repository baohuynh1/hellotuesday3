package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.dto.StudentEnrollmentRequest;
import com.example.courseapi.model.StudentEnrollment;
import com.example.courseapi.service.StudentEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students-enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService studentEnrollmentService;

    @Autowired
    public StudentEnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    // POST /students-enrollments
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enrollStudent(@RequestBody StudentEnrollmentRequest req) {
        StudentEnrollment created = studentEnrollmentService.enrollStudent(
                req.getStudentId(), req.getCourseId());
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Đăng ký khóa học thành công (enrollment id = " + created.getId() + ")")
        );
    }
}
