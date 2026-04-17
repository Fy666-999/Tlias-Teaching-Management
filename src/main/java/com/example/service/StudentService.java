package com.example.service;

import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam param);

    void deleteByIds(Integer[] ids);

    void addStudent(Student student);

    Student getById(Integer id);

    void updateStudent(Student student);

    void updateViolation(Integer id, Short score);
}
