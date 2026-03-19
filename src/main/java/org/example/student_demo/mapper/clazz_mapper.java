package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.student_demo.pojo.clazz;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface clazz_mapper {
    List<clazz> getClazz();
    void deleteClazz(Integer id);
    void addClazz(clazz clazz);
    clazz getClazzById(Integer id);
    void updateClazz(clazz clazz);
    List<clazz> getClazz(@Param("name")String name, @Param("beginDate")LocalDate beginDate, @Param("endDate")LocalDate endDate);
}
