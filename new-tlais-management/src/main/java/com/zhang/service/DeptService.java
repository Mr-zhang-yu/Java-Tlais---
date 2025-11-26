package com.zhang.service;

/**
 * @author Mr.zhang
 * @date 2025/11/24 12:58
 */

import com.zhang.pojo.Dept;

import java.util.List;

/**
 * 接口文档
 * 1.部门管理
 * DeptService实现层用于逻辑处理
 */
public interface DeptService {
    /**
     * 查询所有部门的所有信息
     * @return 返回一个list集合，其中封装了所有部门的信息。
     */
    List<Dept> getAllDepts();

    /**
     * 删除部门所有信息
     * @param id 根据id删除
     */
    void deleteById(Integer id);

    /**
     * 添加部门
     * @param dept 将要添加的部门信息封装到dept实体类中
     */
    void addDept(Dept dept);

    /**
     * 根据id查询部门
     * @param id 查询条件
     * @return 返回查询到的部门属性，并将其封装到Dept类中返回
     */
    Dept getById(Integer id);

    /**
     * 修改部门数据
     * @param dept 修改的参数信息
     */
    void updateDept(Dept dept);
}
