package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
public class ViewController {

    @Autowired
    private StudentRepository studentRepository;

    // 1. 대시보드 화면 보여주기
    @GetMapping("/academy")
    public String showAcademyDashboard(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "students";
    }

    // 2. 신규 학생 저장하기
    @PostMapping("/academy/add")
    public String addStudent(Student student) {
        if (student.getEnrollmentDate() == null) {
            student.setEnrollmentDate(LocalDate.now()); // 등록일이 비어있으면 오늘 날짜로
        }
        if (student.getAttendanceStatus() == null || student.getAttendanceStatus().isEmpty()) {
            student.setAttendanceStatus("출석"); // 기본 상태
        }
        studentRepository.save(student);
        return "redirect:/academy"; // 저장 후 화면 새로고침
    }

    // 3. 학생 삭제하기
    @PostMapping("/academy/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "redirect:/academy";
    }
}