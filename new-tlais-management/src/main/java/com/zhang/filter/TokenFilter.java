package com.zhang.filter;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:46
 */

import com.zhang.utils.CurrentHolder;
import com.zhang.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

/**
 * Filter过滤器的使用
 */
//用于定义过滤器
//urlPatterns = "/*" 表示该过滤器将拦截所有URL请求路径
@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest)servletRequest;
        HttpServletResponse response = (HttpServletResponse)servletResponse;
        //1.获得请求路径
        String requestURI = request.getRequestURI();
        //1.1判断是否为登录路径，如果不是就拦截，如果其中包含了login路径就放行
        if (requestURI.contains("/login")){
            log.info("登录请求，放行");
            filterChain.doFilter(request,response);
            return;
        }
        //2.不是登录请求，获取请求头中的token
        String token = request.getHeader("token");
        //2.1判断token是否存在，如果不存在，说明用户没有登录，返回错误信息（响应401状态码）
        if (token == null || token.isEmpty()){
            log.info("令牌为空");
            response.setStatus(401);
            return;
        }
        //2.2token存在，校验其是否正确，如果校验错误，报401状态码
        try {
            JwtUtils.parseToken(token);
            Claims claims = JwtUtils.parseToken(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
        } catch (Exception e) {
            log.info("令牌非法");
            response.setStatus(401);
            return;
        }
        //3.校验通过，放行
        log.info("令牌合法，放行！");
        filterChain.doFilter(request,response);

        //4. 清空当前线程绑定的id
        CurrentHolder.remove();
    }
}
