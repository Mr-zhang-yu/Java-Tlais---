package com.zhang.controller;

import com.zhang.anno.Log;
import com.zhang.pojo.Clazz;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamClazz;
import com.zhang.pojo.Result;
import com.zhang.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 15:46
 */

/**
 * 3.班级管理
 */
@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    private ClazzService clazzService;
    /**
     * 3.1班级列表查询
     * 请求路径：queryString
     * 请求数据样例：/clazzs?name=java&begin=2023-01-01&end=2023-06-30&page=1&pageSize=5
     * 响应数据：application/json
     */
    @GetMapping
    public Result PageClazzs(QueryParamClazz queryParamClazz){
        log.info("班级列表查询");
        PageResult classPageResult = clazzService.PageClazzs(queryParamClazz);
        return Result.success(classPageResult);
    }
    /**
     * 3.2删除班级
     * 请求参数：路径参数
     * 请求参数样例：/clazzs/5
     * 响应数据：null
     */
    @Log
    @DeleteMapping("/{id}")
    public Result deleteClazz(@PathVariable Integer id){
        log.info("删除班级，参数={}",id);
        clazzService.deleteClazz(id);
        return Result.success();
    }
    /**
     * 3.3添加班级
     * 请求参数：json数据
     * 响应数据：null
     */
    @Log
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz){
        log.info("添加班级，参数={}",clazz);
        clazzService.addClazz(clazz);
        return Result.success();
    }
    /**
     * 3.4根据id查询
     * 请求参数：路径参数
     * 请求参数样例：/clazzs/8
     * 响应数据：json
     */
    @Log
    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id){
        log.info("根据id查询，参数={}",id);
        Clazz clazz = clazzService.getClazzById(id);
        return Result.success(clazz);
    }
    /**
     * 3.5修改班级
     * 请求参数：json格式数据
     * 响应数据：null
     */
    @Log
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz){
        log.info("修改班级,参数={}",clazz);
        clazzService.updateClazz(clazz);
        return Result.success();
    }
    /**
     * 3.6查询所有班级
     * 请求参数：无
     * 响应数据：json
     */

    @GetMapping("/list")
    public Result getAllClazzs(){
        log.info("查询所有班级");
        List<Clazz> clazzList = clazzService.getAllClazzs();
        return Result.success(clazzList);
    }
}
