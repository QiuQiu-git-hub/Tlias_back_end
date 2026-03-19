package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.student_demo.pojo.dept;

import java.util.List;

@Mapper
public interface dept_mapper {
    //@Select("select * from dept")
    public List<dept> getDept();
    public void deleteDept(Integer id);
    public void addDept(dept dept);
    public dept getDeptById(Integer id);
    public void updateDept(dept dept);
}
