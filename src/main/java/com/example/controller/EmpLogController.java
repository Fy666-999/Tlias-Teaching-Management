package com.example.controller;

import com.example.pojo.EmpLogQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.EmpLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log")
public class EmpLogController {

    @Autowired
    private EmpLogService empLogService;

    @GetMapping("/page")
    public Result page(EmpLogQueryParam param) {
        log.info("分页查询日志，参数：{}", param);
        PageResult pageResult = empLogService.page(param);
        return Result.success(pageResult);
    }
}
