package com.example.courseapi.dto;

/**
 * DTO dùng làm @RequestBody cho API POST /students-enrollments.
 * Chỉ cần 2 ID thô từ client — Service sẽ chịu trách nhiệm tìm đối tượng thật.
 */
public class StudentEnrollmentRequest {

    private Long studentId;
    private Long courseId;

    public StudentEnrollmentRequest() {
    }

    public StudentEnrollmentRequest(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}
