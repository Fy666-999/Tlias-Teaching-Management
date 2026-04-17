package com.example.service;

import com.example.pojo.OperateLog;
import com.example.pojo.EmpLogQueryParam;
import com.example.pojo.PageResult;

public interface EmpLogService {
     void insertLog(OperateLog empLog);

     PageResult<OperateLog> page(EmpLogQueryParam param);
}
