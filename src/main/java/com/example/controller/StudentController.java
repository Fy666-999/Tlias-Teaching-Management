package com.example.controller;

import com.example.anno.Log;
import com.example.pojo.Result;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;
import com.example.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result page(StudentQueryParam param){
       log.info("查询所有学生信息");
       return Result.success(studentService.page(param));
    }

    @Log
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable Integer[] ids){
        log.info("批量删除学员，ids: {}", Arrays.toString(ids));
        studentService.deleteByIds(ids);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("添加学员：{}", student);
        studentService.addStudent(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据ID查询学员，id: {}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学员：{}", student);
        studentService.updateStudent(student);
        return Result.success();
    }

    @Log
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Short score){
        log.info("违纪处理，学员ID: {}, 扣分: {}", id, score);
        if(score <= 0){
            return Result.error("违纪扣分必须大于0");
        }
        studentService.updateViolation(id, score);
        return Result.success();
    }
}
