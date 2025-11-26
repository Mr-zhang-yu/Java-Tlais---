package com.zhang.service.impl;

import com.zhang.mapper.DeptMapper;
import com.zhang.pojo.Dept;
import com.zhang.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/24 12:58
 */

/**
 * 接口文档
 * 1.部门管理
 * DeptServiceImpl层 -->即DeptService实现层 用于实现Service层中的逻辑
 */
@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    /**
     * 查询所有部门
     * @return 返回查询到的所有部门。将其封装为list集合返回
     */
    @Override
    public List<Dept> getAllDepts() {
        List<Dept> deptList = deptMapper.selectAllDepts();
        return deptList;
    }

    /**
     * 根据id删除对应的部门信息
     * @param id 根据id删除
     */
    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    /**
     * 添加部门Service的实现
     * @param dept 将要添加的部门信息封装到dept实体类中
     *             此外还需要将创建时间和更新时间一同添加到其中
     */
    @Override
    public void addDept(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        dept.setCreateTime(LocalDateTime.now());
        deptMapper.InsertDept(dept);
    }

    /**
     *
     * @param id 查询条件
     * @return 返回查询的Dept结果
     */
    @Override
    public Dept getById(Integer id) {
        Dept dept = deptMapper.getById(id);
        return dept;
    }

    /**
     *
     * @param dept 修改的参数信息
     */
    @Override
    public void updateDept(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
       deptMapper.updateDept(dept);
    }
}
