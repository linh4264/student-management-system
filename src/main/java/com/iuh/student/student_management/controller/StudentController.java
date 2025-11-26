package com.iuh.student.student_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;

import com.iuh.student.student_management.entity.Student;
import com.iuh.student.student_management.repository.StudentRepository;

import jakarta.validation.Valid;

@Controller // Đánh dấu đây là nơi xử lý yêu cầu web
public class StudentController {

    private final StudentRepository studentRepository;

    // Tiêm (Inject) Repository vào để dùng
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Khi người dùng vào đường dẫn /students
    @GetMapping("/students")
    public String listStudents(Model model) {
        // Lấy danh sách sinh viên từ DB và gửi sang giao diện
        model.addAttribute("students", studentRepository.findAll());
        return "students"; // Trả về file giao diện tên là "students.html"
    }
    // 1. Hiển thị form thêm sinh viên
    @GetMapping("/students/new")
    public String createStudentForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "create_student"; // Trả về file create_student.html sẽ tạo ở bước sau
    }

    // 2. Xử lý lưu sinh viên khi người dùng bấm nút "Lưu"
    @org.springframework.web.bind.annotation.PostMapping("/students")
    public String saveStudent(@Valid @org.springframework.web.bind.annotation.ModelAttribute("student") com.iuh.student.student_management.entity.Student student, 
                              BindingResult result) { // <-- Thêm BindingResult ngay sau Student
        
        // Nếu có lỗi validation (vi phạm luật ở Entity)
        if (result.hasErrors()) {
            return "create_student"; // Trả về lại trang form để hiện lỗi
        }

        studentRepository.save(student);
        return "redirect:/students";
    }
    // 3. Xử lý khi bấm nút "Sửa"
    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@org.springframework.web.bind.annotation.PathVariable Long id, Model model) {
        // Tìm sinh viên trong DB, nếu thấy thì gửi sang form để sửa
        model.addAttribute("student", studentRepository.findById(id).get());
        return "create_student"; // Tận dụng lại form thêm mới để làm form sửa luôn!
    }

    // 4. Xử lý khi bấm nút "Xóa"
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@org.springframework.web.bind.annotation.PathVariable Long id) {
        studentRepository.deleteById(id);
        return "redirect:/students"; // Xóa xong quay lại danh sách
    }
}
