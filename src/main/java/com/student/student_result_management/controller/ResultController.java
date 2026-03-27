package com.student.student_result_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.student_result_management.entity.Result;
import com.student.student_result_management.service.ResultService;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:5173")
public class ResultController {

    @Autowired
    private ResultService resultService;

    @PostMapping
    public Result addResult(@RequestBody Result result) {
        return resultService.addResult(result);
    }

    @GetMapping("/{studentId}")
    public List<Result> getResultByStudent(
            @PathVariable Long studentId) {
        return resultService.getResultByStudent(studentId);
    }
}
