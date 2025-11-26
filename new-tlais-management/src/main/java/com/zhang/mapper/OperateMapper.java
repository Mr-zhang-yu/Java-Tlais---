package com.zhang.mapper;

import com.zhang.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:21
 */
@Mapper
public interface OperateMapper {
    void insert(OperateLog operateLog);
}
