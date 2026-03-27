
package com.student.student_result_management.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.student_result_management.entity.Student;
import com.student.student_result_management.exception.ResourceNotFoundException;
import com.student.student_result_management.repository.StudentRepository;

@Service
public class StudentService {
	private static final Logger logger=LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private EmailService emailService;

    public Student addStudent(Student student) {
    	    logger.info("Adding new student: {}", student.getName());
    	    Student saved = studentRepository.save(student);
    	    
    	    emailService.sendEmail(
    	        saved.getEmail(),
    	        "Welcome to Student Result System!",
    	        "Dear " + saved.getName() + ",\n\n" +
    	        "You have been successfully registered!\n" +
    	        "Department: " + saved.getDepartment() + "\n\n" +
    	        "Best Regards,\nStudent Result System"
    	    );
    	    
    	    return saved;
    }
    

    public List<Student> getAllStudents() {
    	logger.info("Fetching All students..");
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
    	logger.info("Fetching Student with id:{}",id);
        return studentRepository.findById(id)
            .orElseThrow(() -> 
                new ResourceNotFoundException("Student not found by id" +id));
    }

    public void deleteStudent(Long id) {
    	logger.info("Deleteing Student with id:{}",id);
        studentRepository.deleteById(id);
    }
}
