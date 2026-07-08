package com.example.courseapi.dto;

/**
 * DTO dùng làm @RequestBody cho API POST tạo Instructor.
 * Không có field "id" vì Instructor mới luôn được tạo với id = null
 * (JPA/Hibernate sẽ tự sinh id nhờ @GeneratedValue(strategy = GenerationType.IDENTITY)).
 */
public class InstructorCreateRequest {

    private String name;
    private String email;

    public InstructorCreateRequest() {
    }

    public InstructorCreateRequest(String name, String email) {
        this.name = name;
        this.email = email;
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
}
