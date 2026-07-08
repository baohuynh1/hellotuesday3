package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Bắt ResourceNotFoundException ném ra từ tầng Service (VD: findById().orElseThrow())
 * và chuyển thành response HTTP 404 chuẩn hóa, thay vì để lộ lỗi 500 mặc định.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                ApiResponse.failure(e.getMessage())
        );
    }
}
