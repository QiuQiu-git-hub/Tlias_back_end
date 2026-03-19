package org.example.student_demo.controller;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.dept;
import org.example.student_demo.service.dept_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class dept_controller {
    @Autowired dept_service dept_service;
    @GetMapping("/depts")
    public Result getResult(){
        List<dept> data=dept_service.getDept();
        return Result.success(data);
    }
    @DeleteMapping("/depts")
    public Result deleteResult(Integer id){
        dept_service.deleteDept(id);
        return Result.success();
    }
    @PostMapping("/depts")
    public Result addResult(@RequestBody dept dept){
        dept_service.addDept(dept);
        return Result.success();
    }
    //通过id查询单个数据
    @GetMapping("/depts/{id}")
    public Result getResultById(@PathVariable Integer id){
        dept data=dept_service.getDeptById(id);
        return Result.success(data);
    }
    //要传入id和修改的部门
    @PutMapping("/depts")
    public Result updateResult(@RequestBody dept dept){
        dept_service.updateDept(dept);
        return Result.success();
    }
}
