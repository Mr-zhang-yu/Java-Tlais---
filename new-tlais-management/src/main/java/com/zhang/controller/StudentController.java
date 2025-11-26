package com.zhang.controller;

import com.zhang.anno.Log;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamStudent;
import com.zhang.pojo.Result;
import com.zhang.pojo.Student;
import com.zhang.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 17:45
 */

/**
 * 4.学员管理
 */
@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    /**
     * 4.1学员列表管理
     * 请求参数：queryString
     * 请求数据样例：/students?name=张三&degree=1&clazzId=2&page=1&pageSize=5
     * 响应数据：json
     */
    @GetMapping
    public Result PageStudents(QueryParamStudent queryParamStudent){
        log.info("学员列表查询");
        PageResult pageResult = studentService.PageStudent(queryParamStudent);
        return Result.success(pageResult);
    }
    /**
     * 4.2删除学员
     * 请求参数：路径参数
     * 请求参数样例：/students/1,2,3
     * 响应数据：null
     */
    @Log
    @DeleteMapping("/{ids}")
    public Result deleteStudents(@PathVariable List<Integer> ids){
        log.info("删除学员，参数={}",ids);
        studentService.deleteStudents(ids);
        return Result.success();
    }
    /**
     * 4.3添加学员
     * 请求参数：json格式数据
     * 响应数据：null
     */
    @Log
    @PostMapping
    public Result addStudent(@RequestBody Student student){
        log.info("添加学员，参数={}",student);
        studentService.addStudent(student);
        return Result.success();
    }
    /**
     * 4.4根据id查询
     * 请求参数：路径参数
     * 请求参数样例：/students/8
     * 响应数据：json
     */
    @Log
    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id){
        log.info("根据id查询，参数={}",id);
        Student student = studentService.GetStudentById(id);
        return Result.success(student);
    }
    /**
     * 4.5修改学员
     * 请求方式：json
     * 响应数据；null
     */
    @Log
    @PutMapping
    public Result updateStudent(@RequestBody Student student){
        log.info("修改学员,参数={}",student);
        studentService.updateStudent(student);
        return Result.success();
    }
    /**
     * 4.6违纪处理
     * 请求参数：路径参数
     * 响应数据：null
     */
    @Log
    @PutMapping("/violation/{id}/{score}")
    public Result dealWithViolation(@PathVariable Integer id , @PathVariable Integer score){
        log.info("违纪处理，参数={}，{}",id,score);
        studentService.dealWithViolation(id,score);
        return Result.success();
    }
}
