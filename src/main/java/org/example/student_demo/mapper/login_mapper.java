package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.login_info;

@Mapper
public interface login_mapper {
    login_info login(emp emp);
}
