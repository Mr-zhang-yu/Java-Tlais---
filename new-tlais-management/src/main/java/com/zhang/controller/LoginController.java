package com.zhang.controller;

import com.zhang.anno.Log;
import com.zhang.pojo.Emp;
import com.zhang.pojo.QueryParamLogin;
import com.zhang.pojo.Result;
import com.zhang.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:11
 */

/**
 * 6.其他接口
 */
@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private LoginService loginService;
    /**
     * 6.1登录接口
     * 请求参数：json数据
     * 响应数据：json数据
     */
    @Log
    @PostMapping
    public Result Login(@RequestBody Emp emp){
        log.info("登录，参数={}",emp);
        QueryParamLogin queryParamLogin = loginService.login(emp);
        if (queryParamLogin != null) {
            return Result.success(queryParamLogin);
        }
        return Result.error("用户名或密码错误");
    }
}
