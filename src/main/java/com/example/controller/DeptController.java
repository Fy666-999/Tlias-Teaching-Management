package com.example.controller;

import com.example.anno.Log;
import com.example.pojo.Dept;
import com.example.pojo.Result;
import com.example.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;
    @GetMapping//限定只能用GET方式请求
    public Result list(){
        System.out.println("查询所有部门");
        return Result.success(deptService.findallDept());
    }
    @Log
    @DeleteMapping
    public Result delete(Integer id){//形参名和参数名一致，可以不用写注解
        System.out.println("删除部门，id="+id);
        return deptService.deleteById(id);
    }
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept){//@RequestBody将json数据映射为对象
        System.out.println("新增部门，dept="+dept);
        deptService.addDept(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        System.out.println("跟据id查询，id="+id);
        return Result.success(deptService.getById(id));
    }
    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept){
        System.out.println("更新部门");
        deptService.update(dept);
        return Result.success();
    }
}
