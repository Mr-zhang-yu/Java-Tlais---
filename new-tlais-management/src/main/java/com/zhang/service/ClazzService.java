package com.zhang.service;

import com.zhang.pojo.Clazz;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamClazz;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 15:57
 */
public interface ClazzService {
    /**
     * 班级列表查询
     * @return 返回pageResult封装类
     */
    PageResult PageClazzs(QueryParamClazz queryParamClazz);

    /**
     * 删除班级
     * @param id 根基id删除班级
     */
    void deleteClazz(Integer id);

    /**
     * 添加班级
     * @param clazz 请求参数封装到clazz类中
     */
    void addClazz(Clazz clazz);

    /**
     * 根据id查询
     * @param id 请求参数id
     * @return 返回一个clazz类
     */
    Clazz getClazzById(Integer id);

    /**
     * 修改班级
     * @param clazz 参数封装到clazz类中
     */
    void updateClazz(Clazz clazz);

    /**
     * 查询所有班级
     * @return 返回一个封装了所有班级的list集合
     */
    List<Clazz> getAllClazzs();
}
