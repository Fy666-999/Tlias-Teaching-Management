package com.example.service.impl;

import com.example.mapper.EmpExprMapper;
import com.example.mapper.EmpMapper;
import com.example.pojo.*;
import com.example.service.EmpLogService;
import com.example.service.EmpService;
import com.example.util.JwtContext;
import com.example.util.JwtUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    //借助pagehelper的分页方法
    @Override
    public PageResult page(EmpQueryParam  param) {
        //1. 设置PageHelper分页参数
        PageHelper.startPage(param.getPage(), param.getPageSize());
        //2. 执行查询
        List<Emp> empList = empMapper.list(param);
        //3. 封装分页结果
        Page<Emp> p = (Page<Emp>) empList;//Page类是List的子类
        return new PageResult(p.getTotal(), p.getResult());
    }

    @Transactional//添加事务，保证同时成功或者同时失败
    @Override
    public void save(Emp emp) {
        try {
            //1.补全基础属性
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());

            //2.保存员工基本信息
            empMapper.insert(emp);



            //3. 保存员工的工作经历信息 - 批量
            Integer empId = emp.getId();
            List<EmpExpr> exprList = emp.getExprList();
            if(!
                    CollectionUtils.isEmpty(exprList)){
                exprList.forEach(empExpr -> empExpr.setEmpId(empId));
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            OperateLog empLog = new OperateLog();
            empLog.setOperateTime(LocalDateTime.now());
            empLog.setInfo(emp.toString());
            empLogService.insertLog(empLog);
        }
    }

    @Override
    public List<Emp> listAll() {
        return empMapper.listAll();
    }

    @Transactional
    @Override
    public Result deleteByIds(Integer[] ids) {
        // 检查是否有班主任（job=1）
        for (Integer id : ids) {
            long count = empMapper.countHeadTeacherById(id);
            if (count > 0) {
                return Result.error("员工ID为" + id + "的员工是班主任，无法删除");
            }
        }
        empMapper.delete(ids);
        empExprMapper.delete(ids);
        return Result.success();
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getInfo(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
       //1.更新员工信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        //2.跟据员工ID删除员工工作经历信息
        empExprMapper.delete(new Integer[]{emp.getId()});
        //3.保存员工新的工作经历信息
        Integer empId = emp.getId();
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp empLogin = empMapper.getUsernameAndPassword(emp);
        if(empLogin != null){
            Map<String,Object> dataMap = new HashMap<>();
            dataMap.put("id", empLogin.getId());
            dataMap.put("username", empLogin.getUsername());

            String jwt = JwtUtils.generateJwt(dataMap,1);
            
            JwtContext.setJwt(jwt);//利用ThreadLocal保存jwt，方便存储登陆日志信息使用
            
            LoginInfo loginInfo = new LoginInfo(empLogin.getId(), empLogin.getUsername(), empLogin.getName(), jwt);
            return loginInfo;
        }
        return null;
    }


    /*@Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        PageResult<Emp> pageResult = new PageResult<>();
        pageResult.setTotal(empMapper.count());
        Integer start = (page - 1) * pageSize;//计算起始索引
        pageResult.setRows(empMapper.list(start, pageSize));
        return pageResult;

    }常规分页方法*/


}
