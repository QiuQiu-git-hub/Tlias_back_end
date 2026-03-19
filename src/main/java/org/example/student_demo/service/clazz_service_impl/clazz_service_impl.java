package org.example.student_demo.service.clazz_service_impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.student_demo.pojo.clazz;
import org.example.student_demo.pojo.emp;
import org.example.student_demo.pojo.page_result;
import org.example.student_demo.service.clazz_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.student_demo.mapper.clazz_mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class clazz_service_impl implements clazz_service {
    @Autowired clazz_mapper clazz_mapper;
    @Override
    public List<clazz> getClazz() {
        return clazz_mapper.getClazz();
    }
    @Override
    public void deleteClazz(Integer id) {
        clazz_mapper.deleteClazz(id);
    }
    @Override
    public void addClazz(clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazz_mapper.addClazz(clazz);
    }
    @Override
    public clazz getClazzById(Integer id) {
        return clazz_mapper.getClazzById(id);
    }
    @Override
    public void updateClazz(clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazz_mapper.updateClazz(clazz);
    }
    @Override
    public page_result getClazz(Integer page, Integer pageSize, String name, LocalDate beginDate, LocalDate endDate) {
        PageHelper.startPage(page,pageSize);
        List<clazz> rows=clazz_mapper.getClazz(name,beginDate,endDate);
        Page<clazz> p=(Page<clazz>)rows;
        return new page_result(p.getTotal(),p.getResult());
    }
}
