package com.zhang.controller;

import com.zhang.anno.Log;
import com.zhang.pojo.Dept;
import com.zhang.pojo.Result;
import com.zhang.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/24 12:57
 */
/**
 * 接口文档
 * 1.部门管理
 * DeptController层用于接收请求、响应数据
 */
@Slf4j
@RestController
@RequestMapping("/depts") //指定接口
public class DeptController {
    @Autowired
    private DeptService deptService;
    /**
     * 1.1部门列表查询
     */
    @GetMapping
    public Result getAllDepts(){
        log.info("部门列表查询");
        List<Dept> deptList =deptService.getAllDepts();
        return Result.success(deptList);
    }
    /**
     * 1.2删除部门，根据id进行删除
     */
    @Log
    @DeleteMapping
    public Result deleteById(Integer id){
        log.info("删除部门,id={}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    /**
     * 1.3添加部门，添加所采用的格式为json格式，因此要是用@RequestBody注解进行包装
     */
    @Log
    @PostMapping
    public Result addDept(@RequestBody Dept dept){
        log.info("添加部门，Dept={}",dept);
        deptService.addDept(dept);
        return Result.success();
    }
    /**
     * 1.4根据id查询，用于修改部门时的回显,因为其有请求路径，所以需要@PathVariable注解表明请求路径
     * @return 需要返回根据id查询到的部门信息。
     */
    @Log
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询，id={}",id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }
    /**
     * 1.5修改部门
     * 格式：json格式，需要@RequestBody注解
     * 返回：null
     */
    @Log
    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        log.info("修改部门，dept={}",dept);
        deptService.updateDept(dept);
        return Result.success();
    }
}
