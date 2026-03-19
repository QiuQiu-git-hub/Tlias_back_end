package org.example.student_demo.service.login_service_impl;

import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.login_info;
import org.example.student_demo.service.login_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.student_demo.mapper.login_mapper;
@Service
public class login_service_impl implements login_service {
    @Autowired login_mapper login_mapper;
    @Override
    public login_info login(emp emp) {
        return login_mapper.login(emp);
    }
}
