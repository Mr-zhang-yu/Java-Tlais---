// GlobalExceptionHandler.java
package com.zhang.controller;

import com.zhang.exception.ClazzHasStudentException;
import com.zhang.pojo.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局遗产管理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClazzHasStudentException.class)
    public Result handleClazzHasStudentException(ClazzHasStudentException e) {
        return Result.error(e.getMessage());
    }
}
