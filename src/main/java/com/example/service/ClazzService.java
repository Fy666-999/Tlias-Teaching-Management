package com.example.service;

import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;

import java.util.List;

public interface ClazzService {
    void addClazz(Clazz clazz);

    List<Clazz> list();

    PageResult<Clazz> page(ClazzQueryParam param);

    Result deleteById(Integer id);

    Clazz getById(Integer id);

    void update(Clazz clazz);
}
