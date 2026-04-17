package com.example.aop;

import com.example.mapper.LoginLogMapper;
import com.example.pojo.Emp;
import com.example.pojo.EmpLoginLog;
import com.example.pojo.Result;
import com.example.util.JwtContext;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
@Aspect
public class LoginLogApsect {

    @Autowired
    private LoginLogMapper loginLogMapper;

    @Around("execution(* com.example.controller.LoginController.login(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {

        log.info("记录登录日志");
        long startTime = System.currentTimeMillis();
        
        Object result = joinPoint.proceed();
        
        long endTime = System.currentTimeMillis();
        long costTime = endTime - startTime;

        Emp emp = (Emp) joinPoint.getArgs()[0];
        
        EmpLoginLog olog = new EmpLoginLog();
        olog.setUsername(emp.getUsername());
        olog.setPassword(emp.getPassword());
        olog.setLoginTime(LocalDateTime.now());
        
        if (result instanceof Result) {
            Result res = (Result) result;
            olog.setIsSuccess(res.getCode() == 1 ? (short)1 : (short)0);
            
            if (res.getCode() == 1) {
                String jwt = JwtContext.getJwt();
                olog.setJwt(jwt);
            }
        } else {
            olog.setIsSuccess((short)0);
        }
        
        olog.setCostTime(costTime);

        try {
            loginLogMapper.insert(olog);
            log.info("记录登录日志：{}", olog);
        } catch (Exception e) {
            log.error("记录登录日志失败", e);
        }
        
        return result;
    }
}
