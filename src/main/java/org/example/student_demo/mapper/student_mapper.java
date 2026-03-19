package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.student_demo.pojo.student;

import java.util.List;

@Mapper
public interface student_mapper {
    List<student> getStudent(@Param("name") String name, @Param("clazzId") Integer clazzId, @Param("degree") Integer  degree);
    void deleteStudent(@Param("ids") List<Integer> ids);
    student getStudentById(Integer id);
    void updateStudent(student student);
    void updateStudentViolation(@Param("id") Integer id, @Param("score") Integer score);
}
