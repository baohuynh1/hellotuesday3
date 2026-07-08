package com.example.courseapi.dto;

import com.example.courseapi.model.CourseStatus;

/**
 * DTO dùng làm @RequestBody cho API POST tạo Course.
 * instructorId là Long thô (từ phía client gửi lên), Service sẽ chịu trách nhiệm
 * tìm Instructor tương ứng và gán vào Course (tham chiếu đối tượng thật).
 */
public class CourseCreateRequest {

    private String title;
    private CourseStatus status;
    private Long instructorId;

    public CourseCreateRequest() {
    }

    public CourseCreateRequest(String title, CourseStatus status, Long instructorId) {
        this.title = title;
        this.status = status;
        this.instructorId = instructorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }
}
