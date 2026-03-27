package com.student.student_result_management.service;

import com.student.student_result_management.repository.ResultRepository;
import com.student.student_result_management.repository.StudentRepository;
import com.student.student_result_management.entity.Result;
import com.student.student_result_management.entity.Student;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ResultService {
	private static final Logger logger=LoggerFactory.getLogger(ResultService.class);

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Result addResult(Result result) {
    	logger.info("Adding result for student id:{}",result.getStudent().getId());
        // Calculate grade automatically
        int marks = result.getMarks();
        if (marks >= 90) result.setGrade("A+");
        else if (marks >= 80) result.setGrade("A");
        else if (marks >= 70) result.setGrade("B");
        else if (marks >= 60) result.setGrade("C");
        else result.setGrade("F");

        return resultRepository.save(result);
    }

    public List<Result> getResultByStudent(Long studentId) {
    	logger.info("Fetching results for student id:{}",studentId);
        Student student = studentRepository.findById(studentId)
            .orElseThrow(() ->
                new RuntimeException("Student not found!"));
        return resultRepository.findByStudent(student);
    }
}