package com.zhang.service;

import com.zhang.pojo.ClazzNum;
import com.zhang.pojo.JobOption;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.zhang
 * @date 2025/11/25 14:24
 */
public interface ReportService {
    /**
     * 统计员工性别信息
     * @return 返回一个map集合
     */
    List<Map<String, Object>> CountEmpGenderData();

    /**
     * 统计各个职位的员工人数
     * @return 返回一个实体封装类JobOption
     */
    JobOption CountEmpJobData();

    /**
     * 学员学历统计
     * @return 返回一个map集合
     */
    List<Map<String, Object>> CountStudentDegreeData();

    /**
     * 班级人数统计
     * @return 返回一个ClazzNum封装类
     */
    ClazzNum CountStudentCountData();
}
