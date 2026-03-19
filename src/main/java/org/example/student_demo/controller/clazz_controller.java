package org.example.student_demo.controller;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.clazz;
import org.example.student_demo.pojo.page_result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.example.student_demo.service.clazz_service;

import java.time.LocalDate;
import java.util.List;
// ... existing code ...
@RestController
public class clazz_controller {
    @Autowired
    clazz_service clazz_service;

    @DeleteMapping("/clazzs/{id}")
    public Result deleteResult(@PathVariable Integer id) {
        clazz_service.deleteClazz(id);
        return Result.success();
    }
    @GetMapping("/clazzs/list")
    public Result getResult() {
        List<clazz> data=clazz_service.getClazz();
        return Result.success(data);
    }
    @PostMapping("/clazzs")
    public Result addResult(@RequestBody clazz clazz) {
        clazz_service.addClazz(clazz);
        return Result.success();
    }
    @GetMapping("/clazzs/{id}")
    public Result getResultById(@PathVariable Integer id) {
        clazz data=clazz_service.getClazzById(id);
        return Result.success(data);
    }
    @PutMapping("/clazzs")
    public Result updateResult(@RequestBody clazz clazz) {
        clazz_service.updateClazz(clazz);
        return Result.success();
    }
    @GetMapping("/clazzs")
    public Result getEmp(@RequestParam(defaultValue = "1") Integer page,
                         @RequestParam(defaultValue = "10") Integer pageSize,
                         String name,
                         @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate beginDate,
                         @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate endDate){
        page_result data=clazz_service.getClazz(page,pageSize,name,beginDate,endDate);
        return Result.success(data);
    }
}

