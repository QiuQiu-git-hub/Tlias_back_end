package org.example.student_demo.controller;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.page_result;
import org.example.student_demo.pojo.student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.example.student_demo.service.student_service;
import java.time.LocalDate;
import java.util.List;

@RestController
public class student_controller {
    @Autowired student_service student_service;
    @GetMapping("/students")
    public Result getStudent(@RequestParam(defaultValue = "1") Integer page,
                             @RequestParam(defaultValue = "10") Integer pageSize,
                             String name,
                             Integer clazzId,
                             Integer degree){
        page_result data = student_service.getStudent(page, pageSize, name, clazzId, degree);
        return Result.success(data);
    }
    @DeleteMapping("/students/{ids}")
    public Result deleteStudent(@PathVariable List<Integer> ids){
        student_service.deleteStudent(ids);
        return Result.success();
    }
    @GetMapping("/students/{id}")
    public Result getStudentById(@PathVariable Integer id){
        student data = student_service.getStudentById(id);
        return Result.success(data);
    }
    @PutMapping("/students")
    public Result updateStudent(@RequestBody student student){
        student_service.updateStudent(student);
        return Result.success();
    }
    @PutMapping("/students/violation/{id}/{score}")
    public Result updateStudentViolation(@PathVariable Integer id,@PathVariable Integer score){
        student_service.updateStudentViolation(id,score);
        return Result.success();
    }
}

