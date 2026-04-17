package com.example.mapper;

import com.example.pojo.OperateLog;
import com.example.pojo.EmpLogQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OperateLogMapper {
    @Insert("insert into operate_log (operate_time, operate_emp_id, class_name, method_name, method_params, return_value, cost_time) " +
            "values (#{operateTime}, #{operateEmpId}, #{className}, #{methodName}, #{methodParams}, #{returnValue}, #{costTime})")
    public void insert(OperateLog empLog);

    List<OperateLog> page(EmpLogQueryParam param);
}
