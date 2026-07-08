package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.dto.InstructorCreateRequest;
import com.example.courseapi.model.Instructor;
import com.example.courseapi.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // POST /instructors
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createInstructor(@RequestBody InstructorCreateRequest req) {
        Instructor created = instructorService.createInstructor(req);
        // Lưu ý: KHÔNG trả data = created, chỉ trả thông điệp thành công
        // vì Instructor có quan hệ 2 chiều (Instructor <-> Course) dễ gây vòng lặp JSON vô hạn khi serialize
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Tạo giảng viên thành công (id = " + created.getId() + ")")
        );
    }
}
