package org.example.student_demo.service;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.dept;

import java.util.List;

public interface dept_service {
    List<dept> getDept();
    void deleteDept(Integer id);
    void addDept(dept dept);
    dept getDeptById(Integer id);
    void updateDept(dept dept);
}
