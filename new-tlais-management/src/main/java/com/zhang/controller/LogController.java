package com.zhang.controller;

import com.zhang.pojo.OperateLog;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.Result;
import com.zhang.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:42
 */
@Slf4j
@RestController
@RequestMapping("/log/page")
public class LogController {
    @Autowired
    private LogService logService;

    /**
     * 5.5日志列表查询
     * @return 返回日志列表
     */
    @GetMapping
    public Result PageLog(OperateLog operateLog){
        log.info("日志列表查询");
        PageResult pageResult = logService.getPageLog(operateLog);
        return Result.success(pageResult);
    }
}
