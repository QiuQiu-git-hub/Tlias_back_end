package org.example.student_demo.service.student_service_impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.page_result;
import org.example.student_demo.pojo.student;
import org.example.student_demo.service.student_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.student_demo.mapper.student_mapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class student_service_impl implements student_service {
    @Autowired student_mapper student_mapper;
    @Override
    public page_result getStudent(Integer page, Integer pageSize, String name, Integer clazzId, Integer degree) {
        PageHelper.startPage(page,pageSize);
        List<student> rows=student_mapper.getStudent(name,clazzId, degree);
        Page<student> p=(Page<student>)rows;
        return new page_result(p.getTotal(),p.getResult());
    }
    @Override
    public void deleteStudent(List<Integer> ids) {
        student_mapper.deleteStudent(ids);
    }
    @Override
    public student getStudentById(Integer id) {
        return student_mapper.getStudentById(id);
    }
    public void updateStudent(student student) {
        student.setUpdateTime(LocalDateTime.now());
        student_mapper.updateStudent(student);
    }
    @Override
    public void updateStudentViolation(Integer id, Integer score){
        student_mapper.updateStudentViolation(id,score);
    }
}
