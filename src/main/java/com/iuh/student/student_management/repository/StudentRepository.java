package com.iuh.student.student_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.iuh.student.student_management.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Để trống cũng được!
    // JpaRepository đã tự động tạo sẵn các hàm:
    // .save() -> Lưu sinh viên
    // .findAll() -> Lấy danh sách
    // .findById() -> Tìm theo ID
    // .deleteById() -> Xóa
}
