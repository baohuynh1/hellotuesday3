package com.example.courseapi.repository;

import com.example.courseapi.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Không cần viết thêm phương thức nào — JpaRepository đã cung cấp sẵn
 * findAll(), findById(), save(), deleteById()...
 */
@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
