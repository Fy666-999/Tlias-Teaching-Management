package com.example.service;

import com.example.pojo.*;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    PageResult page(EmpQueryParam  param);

    void save(Emp emp);

    List<Emp> listAll();

    Result deleteByIds(Integer[] ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}
