package com.example.courseapi.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity ánh xạ tới bảng "courses" trong PostgreSQL.
 *
 * THAY ĐỔI SO VỚI TRƯỚC:
 * - instructorId (Long thô) -> instructor (@ManyToOne Instructor): tham chiếu đối tượng thật
 * - Thêm quan hệ 1-N với StudentEnrollment (Course là Inverse Side, vì StudentEnrollment
 *   mới là Owner Side giữ khóa ngoại course_id)
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CourseStatus status;

    // ✅ Bước 2: thay Long instructorId bằng tham chiếu đối tượng Instructor
    // Course là Owner Side (giữ khóa ngoại instructor_id) vì có @JoinColumn
    @ManyToOne
    @JoinColumn(name = "instructor_id", nullable = false)
    private Instructor instructor;

    // ✅ Bước 3: quan hệ 1-N với StudentEnrollment
    // Course là Inverse Side (mappedBy) vì StudentEnrollment mới là bên giữ khóa ngoại course_id
    @OneToMany(mappedBy = "course")
    private List<StudentEnrollment> enrollments = new ArrayList<>();

    public Course() {
        // Constructor rỗng bắt buộc để Hibernate khởi tạo entity qua Reflection
    }

    public Course(String title, CourseStatus status, Instructor instructor) {
        this.title = title;
        this.status = status;
        this.instructor = instructor;
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public List<StudentEnrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<StudentEnrollment> enrollments) {
        this.enrollments = enrollments;
    }
}
