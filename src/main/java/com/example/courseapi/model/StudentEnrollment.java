package com.example.courseapi.model;

import jakarta.persistence.*;

/**
 * Entity trung gian (Junction Entity) ánh xạ tới bảng "student_enrollments".
 *
 * Đây là bảng trung gian tường minh để biểu diễn quan hệ N-N giữa
 * Student và Course (một Student có thể đăng ký nhiều Course,
 * một Course có thể có nhiều Student đăng ký).
 *
 * Dùng entity trung gian tường minh (thay vì @ManyToMany thuần) để có thể
 * mở rộng thêm dữ liệu riêng của quan hệ sau này (VD: enrolledDate, grade...).
 *
 * StudentEnrollment là OWNER SIDE của cả 2 quan hệ (với Student và với Course),
 * vì nó giữ 2 khóa ngoại: student_id và course_id.
 */
@Entity
@Table(name = "student_enrollments")
public class StudentEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Owner Side — giữ khóa ngoại student_id
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // Owner Side — giữ khóa ngoại course_id
    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    public StudentEnrollment() {
        // Constructor rỗng bắt buộc cho JPA
    }

    public StudentEnrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
