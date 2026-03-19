package org.example.student_demo.controller;

import org.apache.ibatis.annotations.Param;
import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.page_result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.example.student_demo.service.emp_service;

import java.time.LocalDate;
import java.util.List;

@RestController
public class emp_controller {
    @Autowired emp_service emp_service;
    @GetMapping("/emps")
    public Result getEmp(@RequestParam(defaultValue = "1") Integer page,
                         @RequestParam(defaultValue = "10") Integer pageSize,
                         String name, Integer  gender,
                         @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
                         @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){
        page_result data=emp_service.getEmp(page,pageSize,name,gender,begin,end);
        return Result.success(data);
    }
    @PostMapping("/emps")
    public Result addEmp(@RequestBody emp emp){
        emp_service.addEmp(emp);
        return Result.success();
    }
    //批量删除
    @DeleteMapping("/emps")
        public Result deleteEmp(@RequestParam List<Integer> ids){
        emp_service.deleteEmp(ids);
        return Result.success();
    }
    //根据id查询员工基本信息和工作经历
    @GetMapping("/emps/{id}")
    public Result getEmpById(@PathVariable Integer id){
        emp data=emp_service.getEmpById(id);
        return Result.success(data);
    }
    //修改员工信息和员工工作经历
    @PutMapping("/emps")
    public Result updateEmp(@RequestBody emp emp){
        emp_service.updateEmp(emp);
        return Result.success();
    }
}

