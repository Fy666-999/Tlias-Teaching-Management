package com.example.service.impl;

import com.example.mapper.OperateLogMapper;
import com.example.pojo.OperateLog;
import com.example.pojo.EmpLogQueryParam;
import com.example.pojo.PageResult;
import com.example.service.EmpLogService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void insertLog(OperateLog empLog) {
        operateLogMapper.insert(empLog);
    }

    @Override
    public PageResult<OperateLog> page(EmpLogQueryParam param) {
        // 1. 设置分页参数
        PageHelper.startPage(param.getPage(), param.getPageSize());
        // 2. 执行查询
        List<OperateLog> empLogList = operateLogMapper.page(param);
        // 3. 封装分页结果
        Page<OperateLog> p = (Page<OperateLog>) empLogList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }
}
