package com.example.courseapi.service;

import com.example.courseapi.dto.InstructorCreateRequest;
import com.example.courseapi.exception.ResourceNotFoundException;
import com.example.courseapi.model.Instructor;
import com.example.courseapi.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    // Constructor Injection (không dùng Field Injection)
    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    /**
     * TRƯỚC ĐÂY: instructorRepository.findAll() trả về List<Instructor> thô,
     * dữ liệu lấy từ List in-memory tự quản lý.
     * BÂY GIỜ: findAll() đến từ JpaRepository, Hibernate tự sinh câu
     * "SELECT * FROM instructors" và trả về danh sách thật từ DB.
     */
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    /**
     * TRƯỚC ĐÂY: instructorRepository.findById(id) trả trực tiếp Instructor
     * (hoặc null nếu không tìm thấy).
     * BÂY GIỜ: JpaRepository.findById() trả về Optional<Instructor>,
     * nên cần dùng orElseThrow() để xử lý tường minh trường hợp không tìm thấy.
     */
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy giảng viên với id = " + id));
    }

    /**
     * TRƯỚC ĐÂY: nhận trực tiếp Instructor (kèm id) làm @RequestBody.
     * BÂY GIỜ: nhận DTO InstructorCreateRequest (không có id), tạo entity mới
     * từ dữ liệu request rồi lưu — JPA tự hiểu id = null nghĩa là INSERT (tạo mới).
     */
    public Instructor createInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor(req.getName(), req.getEmail());
        return instructorRepository.save(instructor);
    }
}
