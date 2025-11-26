package com.zhang.mapper;

import com.zhang.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:23
 */
@Mapper
public interface LoginMapper {
    Emp login(Emp emp);
}
