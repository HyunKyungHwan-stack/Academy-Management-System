package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository를 상속받으면, 기본적으로 데이터 저장, 조회, 삭제 기능을 공짜로 쓸 수 있습니다.
public interface StudentRepository extends JpaRepository<Student, Long> {
}