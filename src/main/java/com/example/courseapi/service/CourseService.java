package com.example.courseapi.service;

import com.example.courseapi.dto.CourseCreateRequest;
import com.example.courseapi.dto.CourseUpdateRequest;
import com.example.courseapi.exception.ResourceNotFoundException;
import com.example.courseapi.model.Course;
import com.example.courseapi.model.Instructor;
import com.example.courseapi.repository.CourseRepository;
import com.example.courseapi.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    // Constructor Injection — cần cả 2 Repository vì Course phải tham chiếu tới Instructor
    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public List<Course> findAllCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy khóa học với id = " + id));
    }

    /**
     * ✅ Bước 1: createCourse
     * 1. Tìm Instructor theo instructorId trong request — nếu không thấy, ném ResourceNotFoundException
     * 2. Set đối tượng Instructor thật (không phải Long thô) vào Course
     * 3. Lưu Course
     */
    public Course createCourse(CourseCreateRequest req) {
        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy giảng viên với id = " + req.getInstructorId()));

        Course course = new Course(req.getTitle(), req.getStatus(), instructor);
        return courseRepository.save(course);
    }

    /**
     * ✅ Bước 1: updateCourse — xử lý tương tự createCourse
     * 1. Tìm Course hiện có theo id (Managed entity) — nếu không thấy, ném exception
     * 2. Tìm lại Instructor mới theo instructorId trong request
     * 3. Cập nhật field trên entity đang Managed -> Dirty Checking tự lo phần UPDATE
     */
    public Course updateCourse(Long id, CourseUpdateRequest req) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy khóa học với id = " + id));

        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy giảng viên với id = " + req.getInstructorId()));

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }
}
