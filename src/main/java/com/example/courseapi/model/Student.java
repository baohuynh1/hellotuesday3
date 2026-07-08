package com.example.courseapi.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity ánh xạ tới bảng "students" trong PostgreSQL.
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "email", nullable = false)
    private String email;

    // Inverse Side của quan hệ N-N (thông qua entity trung gian StudentEnrollment)
    // Student KHÔNG giữ khóa ngoại — StudentEnrollment mới là Owner Side (có student_id)
    @OneToMany(mappedBy = "student")
    private List<StudentEnrollment> enrollments = new ArrayList<>();

    public Student() {
        // Constructor rỗng bắt buộc cho JPA
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<StudentEnrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<StudentEnrollment> enrollments) {
        this.enrollments = enrollments;
    }
}
