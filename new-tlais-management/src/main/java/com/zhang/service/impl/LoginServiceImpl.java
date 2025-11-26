package com.zhang.service.impl;

import com.zhang.mapper.LoginMapper;
import com.zhang.pojo.Emp;
import com.zhang.pojo.QueryParamLogin;
import com.zhang.service.LoginService;
import com.zhang.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:16
 */
@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private LoginMapper loginMapper;
    /**
     *
     * @param emp 传递用户名和密码
     * @return 登录的结果
     */
    @Override
    public QueryParamLogin login(Emp emp) {
        //1.调用mapper接口，根据用户名和密码查询员工信息
        Emp e = loginMapper.login(emp);
        //2.判断这个员工是否存在，如果存在就显示登录成功信息，不存在显示登录失败信息
        if(e != null){
            //3生成jwt令牌
            //3.1创建HashMap用来存储jwt载荷中的自定义信息
            Map<String ,Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            //3.2使用jwt工具类将map集合中的数据生成相对应的jwt令牌
            String jwt = JwtUtils.generateJwt(claims);
            return new QueryParamLogin(e.getId(),e.getUsername(),e.getName(),jwt);
        }
        return null;
    }
}
