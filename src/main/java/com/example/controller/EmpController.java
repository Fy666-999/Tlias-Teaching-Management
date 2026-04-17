package com.example.controller;

import com.example.anno.Log;
import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    /*设置分页查询，RequestParam注解用来设定默认值*/
    /*@GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("查询请求参数： {}, {}, {}, {}, {}, {}", page, pageSize, name, gender, begin, end);
        PageResult pageResult = empService.page(page, pageSize, name, gender, begin, end);
        return Result.success(pageResult);
    }*/

    @GetMapping
    public Result page(EmpQueryParam param) {
        log.info("查询请求参数： {}", param);
        PageResult pageResult = empService.page(param);
        return Result.success(pageResult);
    }
    @Log
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("保存员工： {}", emp);
        empService.save(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result listAll() {
        log.info("查询所有员工");
        return Result.success(empService.listAll());
    }

    @Log
    @DeleteMapping
    public Result deleteByIds(Integer[] ids) {
        log.info("批量删除员工： {}", ids);
        return empService.deleteByIds(ids);
    }

    /*更新员工信息时的查询回显*/
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("查询员工： {}", id);
        return Result.success(empService.getInfo(id));
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("更新员工： {}", emp);
        empService.update(emp);
        return Result.success();
    }

}

