package com.zhang.mapper;

import com.zhang.pojo.QueryParamStudent;
import com.zhang.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 17:51
 */
@Mapper
public interface StudentMapper {
    List<Student> getList(QueryParamStudent queryParamStudent);

    void deleteStudents(List<Integer> ids);

    void addStudent(Student student);

    Student getStudentById(Integer id);

    Integer countStudent(Integer id);

    void updateStudent(Student student);
}
