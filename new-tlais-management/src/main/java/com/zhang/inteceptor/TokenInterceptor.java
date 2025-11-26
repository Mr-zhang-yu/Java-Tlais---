package com.zhang.inteceptor;

import com.zhang.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:02
 */
@Component
@Slf4j
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1.获得请求路径
        String requestURI = request.getRequestURI();
        //2.判断请求路径是否为login登录路径
        if (requestURI.contains("/login")){
            return true;
        }
        //3.不是登录请求，获取请求头中的token值
        String token = request.getHeader("token");
        //3.1判断token是否为空
        if (token == null || token.isEmpty()){
            log.info("令牌为空，相应401状态码");
            response.setStatus(401);
            return false;
        }
        //3.2若不为空，校验其jwt令牌的正确性
        try {
            JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("令牌非法，相应401");
            response.setStatus(401);
            return false;
        }
        //4.校验通过，放行
        log.info("令牌合法，放行");
        return true;
    }
}
