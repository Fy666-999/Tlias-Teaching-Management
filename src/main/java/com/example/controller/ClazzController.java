package com.example.controller;

import com.example.anno.Log;
import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    @Log
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz){//@RequestBody注解表示在POST请求体中接收JSON数据
        System.out.println("添加班级");
        clazzService.addClazz(clazz);
        return Result.success();

    }

    @GetMapping("/list")
    public Result list(){
        System.out.println("查询所有班级");
        return Result.success(clazzService.list());
    }

    @GetMapping
    public Result page(ClazzQueryParam param){
        log.info("查询请求参数： {}", param);
        PageResult<Clazz> pageResult = clazzService.page(param);
        return Result.success(pageResult);
    }
    @Log
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除班级，id="+id);
        return clazzService.deleteById(id);
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("跟据id查询，id="+id);
        return Result.success(clazzService.getById(id));
    }
    @Log
    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        System.out.println("更新班级");
        clazzService.update(clazz);
        return Result.success();
    }
}
