package com.zhang.service;

import com.zhang.pojo.OperateLog;
import com.zhang.pojo.PageResult;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:43
 */
public interface LogService {
    /**
     * 日志信息查询
     * @param operateLog 封装日志信息的主体类
     * @return 返回PageResult结果
     */
    PageResult getPageLog(OperateLog operateLog);
}
