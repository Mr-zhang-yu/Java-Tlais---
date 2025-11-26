package com.zhang.controller;


import com.zhang.anno.Log;
import com.zhang.pojo.*;
import com.zhang.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/24 14:29
 */
/**
 * 员工管理
 */
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    /**
     * 2.1员工列表查询，由于员工人数偏多，因此采取分页查询的方法
     * 请求参数：因为其接口文档中请求参数过多，直接写的话会导致代码看起来比较冗余，因此将其要请求的参数封装到一个类中是一个比较不错的选择
     * 响应数据为 ：total：统计总共有多少名员工
     *            rows：员工列表
     * 因此需要一个实体类来封装分页结果，定义一个PageResult()
     */
    @GetMapping
    public Result getPageList(QueryParamEmp queryParamEmp){
        log.info("员工列表查询,请求参数={}",queryParamEmp);
        PageResult pageResult = empService.getPageList(queryParamEmp);
        return Result.success(pageResult);
    }
    /**
     * 2.2删除员工信息
     * 请求参数：数组array，因为员工人数多因此设计批量删除的操作，又因为批量删除需要传递多个id因此采用数组或者List集合存储，这里推荐List集合
     * 相应数据：null
     */
    @Log
    @DeleteMapping
    public Result deleteByIds(@RequestParam List<Integer> ids){
        log.info("删除员工，删除id={}",ids);
        empService.deleteByIds(ids);
        return Result.success();
    }
    /**
     * 2.3添加员工
     * 请求参数：json数据，包含员工所有的信息，以及其工作经历信息
     * 响应数据：null
     */
    @Log
    @PostMapping
    public Result addEmpAndEmpExpr(@RequestBody Emp emp){
        log.info("添加员工，Emp={}",emp);
        empService.addEmpAndEmpExpr(emp);
        return Result.success();
    }
    /**
     * 2.4根据id查询，用于修改回显
     * 请求参数：路径参数，需要用到@PathVariable注解表明路径
     * 响应数据：json格式的数据，需要一个包装类将数据包装起来放入Result中
     */
    @Log
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询，id={}",id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }
    /**
     * 2.5修改员工
     * 请求参数：json格式的数据，也就是Emp员工数据以及EmpExpr工作经历数据
     * 响应数据：null
     */
    @Log
    @PutMapping
    public Result updateEmpAndEmpExpr(@RequestBody Emp emp){
        log.info("修改员工，emp={}",emp);
        empService.UpdateEmpAndEmpExpr(emp);
        return Result.success();
    }
    /**
     * 2.6查询全部员工
     * 请求参数：无
     * 相应参数：json数据，封装了emp中各项信息
     */

    @GetMapping("/list")
    public Result getAllEmps(){
        log.info("查询全部员工");
        List<Emp> empList = empService.getAllEmps();
        return Result.success(empList);
    }


}
