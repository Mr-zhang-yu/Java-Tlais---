package com.zhang.service;

import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamStudent;
import com.zhang.pojo.Student;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 17:50
 */
public interface StudentService {
    /**
     * 学员列表查询
     * @param queryParamStudent 请求参数封装到queryParamStudent中
     * @return 然会结果封装到PageResult中
     */
    PageResult PageStudent(QueryParamStudent queryParamStudent);

    /**
     * 批量删除学员
     * @param ids 要删除学员的id
     */
    void deleteStudents(List<Integer> ids);

    /**
     * 添加学员
     * @param student 要添加学员的信息封装到student实体类中
     */
    void addStudent(Student student);

    /**
     * 根据id查询
     * @param id 请求参数
     * @return 返回一个封装了所有学员信息的Student类
     */
    Student GetStudentById(Integer id);

    /**
     * 修改学员信息
     * @param student 封装的json数据
     */
    void updateStudent(Student student);

    /**
     * 违纪处理
     * @param id 违纪学生的id
     * @param score 违纪分数
     */
    void dealWithViolation(Integer id, Integer score);
}
