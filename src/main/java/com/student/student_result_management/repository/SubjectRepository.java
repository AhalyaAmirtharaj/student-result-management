package com.student.student_result_management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.student_result_management.entity.Subject;

@Repository
public interface SubjectRepository 
    extends JpaRepository<Subject, Long> {
}
