package org.example.student_demo.service;

import org.example.student_demo.pojo.job_option;

import java.util.List;
import java.util.Map;

public interface report_service {
    job_option getEmpJobData();
    List<Map> getEmpGenderData();
}
