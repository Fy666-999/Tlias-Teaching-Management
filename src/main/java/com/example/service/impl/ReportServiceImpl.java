package com.example.service.impl;

import com.example.mapper.ClazzMapper;
import com.example.mapper.EmpMapper;
import com.example.mapper.StudentMapper;
import com.example.pojo.ClazzStudentOption;
import com.example.pojo.JobOption;
import com.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper reportMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ClazzMapper clazzMapper;
    @Override
    public JobOption getEmpJobData() {
        /*数据库返回的是MAP对象，每次查询结果例如：pos: "班主任", total: 5，会生成两个键值对，也就是说会生成一个MAP集合里
          面包含两个键值对，而整个语句查询完会有好几个MAP集合，所以要存在List集合当中；因为每个MAP集合有两种value值：数字和
          转化成职位的字符串，所以MAP的value泛型为object*/
        List<Map<String,Object>> list = reportMapper.countEmpJobData();
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();
        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map> getEmpGenderData() {
        return reportMapper.countEmpGenderData();
    }

    @Override
    public List<Map> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();
    }

    @Override
    public ClazzStudentOption getStudentCountData() {
        List<Map<String,Object>> list = clazzMapper.countStudentCountData();
        List<Object> clazzList = list.stream().map(dataMap -> dataMap.get("name")).toList();
        List<Object> studentList = list.stream().map(dataMap -> dataMap.get("total")).toList();
        return new ClazzStudentOption(clazzList, studentList);
    }
}
