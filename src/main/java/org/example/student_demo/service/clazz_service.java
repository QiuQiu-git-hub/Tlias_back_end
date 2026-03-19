package org.example.student_demo.service;

import org.example.student_demo.pojo.clazz;
import org.example.student_demo.pojo.page_result;

import java.time.LocalDate;
import java.util.List;

public interface clazz_service {
    List<clazz> getClazz();
    void deleteClazz(Integer id);
    void addClazz(clazz clazz);
    clazz getClazzById(Integer id);
    void updateClazz(clazz clazz);
    page_result getClazz(Integer page, Integer pageSize, String name, LocalDate beginDate, LocalDate endDate);
}
