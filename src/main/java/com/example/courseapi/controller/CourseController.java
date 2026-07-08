package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.dto.CourseCreateRequest;
import com.example.courseapi.dto.CourseUpdateRequest;
import com.example.courseapi.model.Course;
import com.example.courseapi.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // POST /courses
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createCourse(@RequestBody CourseCreateRequest req) {
        Course created = courseService.createCourse(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Tạo khóa học thành công (id = " + created.getId() + ")")
        );
    }

    // PUT /courses/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateCourse(
            @PathVariable Long id, @RequestBody CourseUpdateRequest req) {
        courseService.updateCourse(id, req);
        return ResponseEntity.ok(
                ApiResponse.success("Cập nhật khóa học thành công (id = " + id + ")")
        );
    }
}
