package com.zhang.aop;

import com.zhang.anno.Log;
import com.zhang.mapper.OperateMapper;
import com.zhang.pojo.OperateLog;
import com.zhang.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:12
 */
@Slf4j
@Component
@Aspect
public class OperationLogAspect {
    @Autowired
    private OperateMapper operateMapper;

    @Around("@annotation(log)")
    public Object around(ProceedingJoinPoint pjp, Log log) throws Throwable {
        //1.记录开始时间
        long startTime = System.currentTimeMillis();
        //2.执行原始方法
        Object result = pjp.proceed();
        //3.记录结束时间
        long endTime = System.currentTimeMillis();
        //4.耗时
        long costTime = endTime - startTime;
        //5.构建日志主体
        OperateLog operateLog = new OperateLog();
        //5.1获取操作对象的id
        operateLog.setOperateEmpId(getCurrentUserId());
        //5.2获取操作时间
        operateLog.setOperateTime(LocalDateTime.now());
        //5.3获取操作方法名
        operateLog.setMethodName(pjp.getSignature().getName());
        //5.4获得操作的类名
        operateLog.setClassName(pjp.getTarget().getClass().getName());
        //5.5获得操作的返回值
        operateLog.setReturnValue(result.toString());
        //5.6获取操作参数
        operateLog.setMethodParams(Arrays.toString(pjp.getArgs()));
        //5.7获得操作耗时
        operateLog.setCostTime(costTime);

        //插入日志
        operateMapper.insert(operateLog);
        return result;
    }

    private Integer getCurrentUserId() {
        return CurrentHolder.getCurrentId();
    }
}
