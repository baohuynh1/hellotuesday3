package com.example.courseapi.exception;

/**
 * Exception dùng để báo lỗi khi không tìm thấy bản ghi theo ID.
 * Là RuntimeException (unchecked) để không bắt buộc khai báo "throws" ở mọi tầng gọi.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
