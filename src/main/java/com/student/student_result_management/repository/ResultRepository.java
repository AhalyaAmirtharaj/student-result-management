package com.student.student_result_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.student_result_management.entity.Result;
import com.student.student_result_management.entity.Student;

import java.util.List;

@Repository
public interface ResultRepository 
    extends JpaRepository<Result, Long> {
    
    List<Result> findByStudent(Student student);
}
