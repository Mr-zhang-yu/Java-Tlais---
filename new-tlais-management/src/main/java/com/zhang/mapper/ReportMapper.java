package com.zhang.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.zhang
 * @date 2025/11/25 14:24
 */
@Mapper
public interface ReportMapper {
    @MapKey("name")
    List<Map<String, Object>> CountEmpGenderData();
    @MapKey("name")
    List<Map<String, Object>> CountEmpJobData();
    @MapKey("name")
    List<Map<String, Object>> CountStudentDegreeData();
    @MapKey("name")
    List<Map<String, Object>> CountStudentCountData();
}
