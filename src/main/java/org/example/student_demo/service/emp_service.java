package org.example.student_demo.service;

import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.page_result;

import java.time.LocalDate;
import java.util.List;

public interface emp_service {
    void deleteEmp(List<Integer> ids);
    void addEmp(emp emp);
    page_result getEmp(Integer page, Integer pageSize, String name, Integer  gender, LocalDate begin,LocalDate  end);
    emp getEmpById(Integer id);
    void updateEmp(emp emp);
}
