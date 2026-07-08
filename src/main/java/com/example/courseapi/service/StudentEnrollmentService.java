package com.example.courseapi.service;

import com.example.courseapi.exception.ResourceNotFoundException;
import com.example.courseapi.model.Course;
import com.example.courseapi.model.Student;
import com.example.courseapi.model.StudentEnrollment;
import com.example.courseapi.repository.CourseRepository;
import com.example.courseapi.repository.StudentEnrollmentRepository;
import com.example.courseapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentEnrollmentService {

    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentEnrollmentService(
            StudentEnrollmentRepository studentEnrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository) {
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    /**
     * ✅ Bước 2: enrollStudent
     * 1. Tìm Student theo studentId — nếu không thấy, ném exception
     * 2. Tìm Course theo courseId — nếu không thấy, ném exception
     * 3. Khởi tạo StudentEnrollment, set 2 tham chiếu đối tượng thật (Student, Course)
     * 4. Lưu xuống DB — Hibernate tự sinh INSERT với student_id, course_id là khóa ngoại
     */
    public StudentEnrollment enrollStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy sinh viên với id = " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy khóa học với id = " + courseId));

        StudentEnrollment enrollment = new StudentEnrollment(student, course);
        return studentEnrollmentRepository.save(enrollment);
    }
}
