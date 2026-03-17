package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List; // 리스트 기능을 사용하기 위해 꼭 필요합니다.

@RestController
public class MainController {

    // 1. 방금 만든 심부름꾼(Repository)을 컨트롤러로 불러옵니다.
    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/")
    public String hello() {
        return "🎉 학사 관리 시스템 웹 서버 접속 완료! (Port: 9090)";
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "OK - 서버가 정상적으로 살아있습니다.";
    }

    // 2. 대망의 하이라이트! DB 데이터를 화면에 뿌려주는 새로운 주소입니다.
    @GetMapping("/students")
    public List<Student> getStudentList() {
        // 심부름꾼에게 "DB의 STUDENTS 테이블에 있는 거 다 가져와!"라고 명령합니다.
        return studentRepository.findAll();
    }
}