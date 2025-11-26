package com.zhang.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zhang.exception.ClazzHasStudentException;
import com.zhang.mapper.ClazzMapper;
import com.zhang.mapper.StudentMapper;
import com.zhang.pojo.*;
import com.zhang.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 15:57
 */
@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;
    /**
     * 班级列表查询，使用了PageHelper插件帮助分页
     * @return 将数据封装到PageResult中传递给前端
     */
    @Override
    public PageResult PageClazzs(QueryParamClazz queryParamClazz) {
        //1.利用PageHelper插件进行分页设置
        PageHelper.startPage(queryParamClazz.getPage(),queryParamClazz.getPageSize());
        //2.进行班级列表查询
        List<Clazz> clazzList = clazzMapper.getList(queryParamClazz);
        //4.强转为Page格式
        Page<Clazz> page = (Page<Clazz>) clazzList;
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 删除班级
     *
     * @param id 根基id删除班级
     */

    @Override
    public void deleteClazz(Integer id) {
        Integer num = studentMapper.countStudent(id);
        if (num > 0) {
            throw new ClazzHasStudentException("对不起, 该班级下有学生, 不能直接删除");
        }
        clazzMapper.deleteClazz(id);
    }

    /**
     * 添加班级
     * @param clazz 请求参数封装到clazz类中
     */
    @Override
    public void addClazz(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.addClazz(clazz);
    }

    /**
     * 根基id查询
     * @param id 请求参数id
     * @return 返回一个clazz类
     */
    @Override
    public Clazz getClazzById(Integer id) {
        return clazzMapper.getClazzById(id);
    }

    /**
     *
     * @param clazz 参数封装到clazz类中
     */
    @Override
    public void updateClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
       clazzMapper.updateClazz(clazz);
    }

    /**
     *
     * @return 返回一个封装了所有班级数据的集合
     */
    @Override
    public List<Clazz> getAllClazzs() {
        return clazzMapper.getAllClazzs();
    }
}
