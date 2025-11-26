package com.zhang.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zhang.exception.ClazzHasStudentException;
import com.zhang.mapper.StudentMapper;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamStudent;
import com.zhang.pojo.Student;
import com.zhang.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 17:50
 */
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    /**
     *
     * @param queryParamStudent 请求参数封装到queryParamStudent中
     * @return 返回结果封装到PageResult中
     */
    @Override
    public PageResult PageStudent(QueryParamStudent queryParamStudent) {
        //1.设置分页插件所需的参数
        PageHelper.startPage(queryParamStudent.getPage(), queryParamStudent.getPageSize());
        //2.学员列表查询
        List<Student> studentList = studentMapper.getList(queryParamStudent);
        //3.强制转换为Page
        Page<Student> studentPage = (Page<Student>) studentList;
        return new PageResult(studentPage.getTotal(), studentPage.getResult());
    }

    /**
     *
     * @param ids 要删除学员的id
     */
    @Override
    public void deleteStudents(List<Integer> ids) {
        studentMapper.deleteStudents(ids);
    }

    /**
     *
     * @param student 要添加学员的信息封装到student实体类中
     */
    @Override
    public void addStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.addStudent(student);
    }

    /**
     *
     * @param id 请求参数
     * @return 返回查询结果
     */
    @Override
    public Student GetStudentById(Integer id) {
        return studentMapper.getStudentById(id);
    }

    /**
     *
     * @param student 封装的json数据
     */
    @Override
    public void updateStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateStudent(student);
    }

    /**
     *
     * @param id    违纪学生的id
     * @param score 违纪分数
     */
    @Override
    public void dealWithViolation(Integer id, Integer score) {
        //1.找到违纪学生
        Student student = studentMapper.getStudentById(id);
        //2.查看加分是否合理
        if (score <= 0 ){
            throw new ClazzHasStudentException("加分不合理!!");
        }
        //3.增加违纪分数
        short newScore = (short) (score + student.getViolationScore());
        student.setViolationScore(newScore);
        //4.增加违纪次数
        short newCount = (short) (student.getViolationCount() + 1);
        student.setViolationCount(newCount);
        //5.更新数据库
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateStudent(student);
    }
}
