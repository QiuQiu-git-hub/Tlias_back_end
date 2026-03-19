package org.example.student_demo.service.dept_service_impl;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.dept;
import org.example.student_demo.service.dept_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.student_demo.mapper.dept_mapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class dept_service_impl implements dept_service {
    @Autowired dept_mapper dept_mapper;
    @Override
    public List<dept> getDept() {
        return dept_mapper.getDept();
    }
    @Override
    public void deleteDept(Integer id) {
        dept_mapper.deleteDept(id);
    }
    @Override
    public void addDept(dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        dept_mapper.addDept(dept);
    }
    @Override
    public dept getDeptById(Integer id) {
        return dept_mapper.getDeptById(id);
    }
    @Override
    public void updateDept(dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        dept_mapper.updateDept(dept);
    }
}
