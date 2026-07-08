package com.example.courseapi.model;

/**
 * Trạng thái của một khóa học.
 * Dùng @Enumerated(EnumType.STRING) khi ánh xạ vào Entity để Hibernate
 * lưu tên enum dạng chuỗi (VD: "PUBLISHED") thay vì số thứ tự (0,1,2...),
 * giúp dữ liệu trong DB dễ đọc và an toàn hơn khi thêm/bớt giá trị enum về sau.
 */
public enum CourseStatus {
    DRAFT,       // Khóa học đang soạn thảo, chưa công khai
    PUBLISHED,   // Khóa học đã xuất bản, học viên có thể đăng ký
    ARCHIVED     // Khóa học đã lưu trữ, không còn hoạt động
}
