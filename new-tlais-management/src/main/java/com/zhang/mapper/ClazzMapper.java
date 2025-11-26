package com.zhang.mapper;

import com.zhang.pojo.Clazz;
import com.zhang.pojo.QueryParamClazz;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 15:56
 */
@Mapper
public interface ClazzMapper {
    List<Clazz> getList(QueryParamClazz queryParamClazz);

    void deleteClazz(Integer id);

    void addClazz(Clazz clazz);

    Clazz getClazzById(Integer id);

    void updateClazz(Clazz clazz);

    List<Clazz> getAllClazzs();
}
