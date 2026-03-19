package org.example.student_demo.service;

import org.example.student_demo.pojo.page_result;
import org.example.student_demo.pojo.student;

import java.util.List;

public interface student_service {
    page_result getStudent(Integer page, Integer pageSize, String name, Integer clazzId, Integer degree);
    void deleteStudent(List<Integer> ids);
    student getStudentById(Integer id);
    void updateStudent(student student);
    void updateStudentViolation(Integer id, Integer Score);
}
