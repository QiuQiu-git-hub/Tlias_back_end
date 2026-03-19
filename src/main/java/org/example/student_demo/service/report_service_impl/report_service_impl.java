package org.example.student_demo.service.report_service_impl;

import org.example.student_demo.pojo.job_option;
import org.example.student_demo.service.report_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.student_demo.mapper.report_mapper;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class report_service_impl  implements report_service {
    @Autowired
    report_mapper report_mapper;
    @Override
    public job_option getEmpJobData() {
        List<Map<String,Object>> jobList=report_mapper.getEmpJobData();
        List<Object> pos =jobList.stream().map(dataMap -> dataMap.get("pos")). collect(Collectors.toList()) ;
        List<Object> total =jobList.stream().map(dataMap -> dataMap.get("total")).collect(Collectors.toList());
        return new job_option(pos,total);
    }
    @Override
    public List<Map> getEmpGenderData() {
        return report_mapper.getEmpGenderData();
    }
}
