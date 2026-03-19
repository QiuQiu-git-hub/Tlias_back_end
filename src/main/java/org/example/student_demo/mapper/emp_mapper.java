package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.job_option;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface emp_mapper {
    //long getTotal();
    //多个参数起名字
    List<emp> getEmp(@Param("name") String name, @Param("gender") Integer gender, @Param("begin") LocalDate begin, @Param("end") LocalDate end);
    void addEmp(emp emp);
    void deleteEmp(@Param("ids") List<Integer> ids);
    emp getEmpById(Integer id);
    void updateEmp(emp emp);
}
