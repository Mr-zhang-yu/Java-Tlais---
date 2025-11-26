package com.zhang.config;

import com.zhang.filter.TokenFilter;
import com.zhang.inteceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author Mr.zhang
 * @date 2025/11/26 13:08
 */
/*
    配置类
 */
//@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private TokenInterceptor tokenInterceptor;
    /**
     * 添加拦截器到注册表中
     *
     * @param registry 拦截器注册表对象，用于管理拦截器的注册和配置
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册demo拦截器并配置拦截路径模式
        registry.addInterceptor(tokenInterceptor).addPathPatterns("/**");
    }
}
