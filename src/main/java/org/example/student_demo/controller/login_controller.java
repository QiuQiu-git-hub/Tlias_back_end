package org.example.student_demo.controller;

import org.example.student_demo.pojo.Result;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.login_info;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.example.student_demo.service.login_service;
@RestController
public class login_controller {
    @Autowired login_service login_service;
    @PostMapping("/login")
    public Result login(@RequestBody emp emp){
        login_info info=login_service.login(emp);
        if(info!=null) {
            return Result.success(info);
        }else{
            return Result.error("用户名或密码错误");
        }
    }
}
