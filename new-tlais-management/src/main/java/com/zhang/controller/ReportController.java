package com.zhang.controller;

import com.zhang.anno.Log;
import com.zhang.pojo.ClazzNum;
import com.zhang.pojo.JobOption;
import com.zhang.pojo.Result;
import com.zhang.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.zhang
 * @date 2025/11/25 14:21
 */

/**
 * 5.数据统计
 */
@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;
    /**
     *5.1员工性别统计
     * 请求参数：无
     * 响应格式：json
     */
    @Log
    @GetMapping("/empGenderData")
    public Result empGenderData(){
        log.info("统计员工性别信息");
        List<Map<String,Object>> list = reportService.CountEmpGenderData();
        return Result.success(list);
    }
    /**
     * 5.2统计各个职位的员工人数
     * 请求参数：无
     * 响应格式:json
     */
    @Log
    @GetMapping("/empJobData")
    public Result empJobData(){
        log.info("统计个职位的员工人数");
        JobOption jobOption = reportService.CountEmpJobData();
        return Result.success(jobOption);
    }
    /**
     * 5.3学员学历统计
     * 请求参数：无
     * 响应数据：json
     */
    @Log
    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){
        log.info("学员学历统计");
        List<Map<String,Object>> mapList = reportService.CountStudentDegreeData();
        return Result.success(mapList);
    }
    /**
     * 班级人数统计
     * 请求参数：无
     * 响应数据：json
     */
    @Log
    @GetMapping("/studentCountData")
    public Result studentCountData(){
        log.info("班级人数统计");
        ClazzNum clazzNum = reportService.CountStudentCountData();
        return Result.success(clazzNum);
    }
}
