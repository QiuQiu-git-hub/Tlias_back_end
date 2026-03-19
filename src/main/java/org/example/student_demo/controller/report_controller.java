package org.example.student_demo.controller;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.job_option;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.student_demo.service.report_service;

import java.util.List;
import java.util.Map;

@RestController
public class report_controller {
    @Autowired report_service report_service;
    @GetMapping("/report/empJobData")
    public Result getEmpJobData(){
        job_option data=report_service.getEmpJobData();
        return Result.success(data);
    }
    @GetMapping("/report/empGenderData")
    public Result getEmpGenderData(){
        List<Map> data=report_service.getEmpGenderData();
        return Result.success(data);
    }
}
