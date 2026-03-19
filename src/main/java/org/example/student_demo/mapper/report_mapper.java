package org.example.student_demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.student_demo.pojo.job_option;

import java.util.List;
import java.util.Map;

@Mapper
public interface report_mapper {
    List<Map<String,Object>> getEmpJobData();
    List<Map> getEmpGenderData();
}
