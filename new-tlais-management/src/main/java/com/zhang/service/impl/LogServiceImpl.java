package com.zhang.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zhang.mapper.LogMapper;
import com.zhang.pojo.OperateLog;
import com.zhang.pojo.PageResult;
import com.zhang.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:43
 */
@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private LogMapper logMapper;
    /**
     *
     * @param operateLog 封装日志信息的主体类
     * @return 返回分页结果
     */
    @Override
    public PageResult getPageLog(OperateLog operateLog) {
        PageHelper.startPage(operateLog.getPage(),operateLog.getPageSize());
        List<OperateLog> operateLogList = logMapper.getList(operateLog);
        Page<OperateLog> p = (Page<OperateLog>) operateLogList;
        return new PageResult<>(p.getTotal(),p.getResult());
    }
}
