package com.zhang.mapper;

import com.zhang.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/24 12:58
 */
/**
 * 接口文档
 * 1.部门管理
 * DeptMapper层,用于访问数据
 */
@Mapper
public interface DeptMapper {

    List<Dept> selectAllDepts();

    void deleteById(Integer id);

    void InsertDept(Dept dept);

    Dept getById(Integer id);

    void updateDept(Dept dept);
}
