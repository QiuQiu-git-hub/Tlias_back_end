package org.example.student_demo.service.emp_service_impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.emp_expr;
import org.example.student_demo.pojo.page_result;
import org.example.student_demo.service.emp_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.student_demo.mapper.emp_mapper;
import org.example.student_demo.mapper.emp_expr_mapper;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class emp_service_impl implements emp_service {
    @Autowired emp_mapper emp_mapper;
    @Autowired emp_expr_mapper emp_expr_mapper;
    @Override
    public page_result getEmp(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end){
        //long total=emp_mapper.getTotal();
        PageHelper.startPage(page,pageSize);
        List<emp> rows=emp_mapper.getEmp(name,gender,begin,end);
        Page<emp> p=(Page<emp>)rows;
        return new page_result(p.getTotal(),p.getResult());
    }
    @Override
    public void addEmp(emp emp){
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        emp_mapper.addEmp(emp);
        Integer id=emp.getId();
        List<emp_expr> exprList=emp.getExprList();
        for(emp_expr expr:exprList){
            expr.setEmpId(id);
        }
        emp_expr_mapper.addEmpExpr(exprList);
    }
    @Override
    public void deleteEmp(List<Integer> ids){
        emp_mapper.deleteEmp(ids);
        //删除员工工作经历
        emp_expr_mapper.deleteEmpExpr(ids);
    }
    @Override
    public emp getEmpById(Integer id){
        return emp_mapper.getEmpById(id);
    }
    @Override
    public void updateEmp(emp emp){
        emp.setUpdateTime(LocalDateTime.now());
        emp_mapper.updateEmp(emp);
        emp_expr_mapper.deleteEmpExpr(Arrays.asList(emp.getId()));
        Integer id=emp.getId();
        List<emp_expr> emp_exprList=emp.getExprList();
        for(emp_expr expr:emp_exprList){
            expr.setEmpId(id);
        }
        emp_expr_mapper.addEmpExpr(emp_exprList);
    }
}
