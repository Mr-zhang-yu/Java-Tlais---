package com.zhang.mapper;

import com.zhang.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:43
 */
@Mapper
public interface LogMapper {
    List<OperateLog> getList(OperateLog operateLog);
}
