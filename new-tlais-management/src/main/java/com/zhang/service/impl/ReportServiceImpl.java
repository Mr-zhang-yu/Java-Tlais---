package com.zhang.service.impl;

import com.zhang.mapper.ReportMapper;
import com.zhang.pojo.ClazzNum;
import com.zhang.pojo.JobOption;
import com.zhang.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.zhang
 * @date 2025/11/25 14:25
 */
@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private ReportMapper reportMapper;

    /**
     *
     * @return 返回一个Map集合
     */
    @Override
    public List<Map<String, Object>> CountEmpGenderData() {
        return reportMapper.CountEmpGenderData();
    }

    /**
     *
     * @return 返回一个JobOption封装类
     */
    @Override
    public JobOption CountEmpJobData() {
        List<Map<String,Object>> mapList =  reportMapper.CountEmpJobData();
        List<Object> job = mapList.stream().map(dataMap -> dataMap.get("job")).toList();
        List<Object> data = mapList.stream().map(dataMap -> dataMap.get("data")).toList();
        return new JobOption(job,data);
    }

    /**
     *
     * @return 返回一个map集合
     */
    @Override
    public List<Map<String, Object>> CountStudentDegreeData() {
        return reportMapper.CountStudentDegreeData();
    }

    /**
     *
     * @return 返回ClazzNum
     */
    @Override
    public ClazzNum CountStudentCountData() {
       List<Map<String,Object>> clazzNums =  reportMapper.CountStudentCountData();
        List<Object> clazz = clazzNums.stream().map(dataMap -> dataMap.get("name")).toList();
        List<Object> data = clazzNums.stream().map(dataMap -> dataMap.get("data")).toList();
        return new ClazzNum(clazz,data);
    }
}
