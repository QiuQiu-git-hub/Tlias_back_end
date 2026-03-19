package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.student_demo.pojo.emp_expr;

import java.util.List;
@Mapper
public interface emp_expr_mapper {
    //List也要使用Param参数
    void addEmpExpr(@Param("exprList") List<emp_expr> exprList);
    void deleteEmpExpr(@Param("ids") List<Integer> ids);
}
