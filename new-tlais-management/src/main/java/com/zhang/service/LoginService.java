package com.zhang.service;

import com.zhang.pojo.Emp;
import com.zhang.pojo.QueryParamLogin;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:16
 */
public interface LoginService {
    /**
     * 登录操作
     * @param emp 传递用户名和密码
     * @return 返回登录成功还是失败
     */
    QueryParamLogin login(Emp emp);
}
