package com.example.service;

import com.example.pojo.Dept;
import com.example.pojo.Result;
import org.springframework.stereotype.Service;

import java.util.List;


public interface DeptService {
    List<Dept> findallDept();

    Result deleteById(Integer id);

    void addDept(Dept dept);

    Dept getById(Integer id);

    void update(Dept dept);
}
