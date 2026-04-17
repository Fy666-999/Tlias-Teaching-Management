package com.example.service;

import com.example.pojo.ClazzStudentOption;
import com.example.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map> getEmpGenderData();

    List<Map> getStudentDegreeData();

    ClazzStudentOption getStudentCountData();
}
