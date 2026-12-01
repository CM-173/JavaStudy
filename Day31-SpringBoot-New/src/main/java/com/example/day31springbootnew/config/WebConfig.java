package com.example.day31springbootnew.config;

import com.example.day31springbootnew.interceptor.JwtInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final JwtInterceptor jwtInterceptor;

    public WebConfig(JwtInterceptor jwtInterceptor) {
        this.jwtInterceptor = jwtInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/**")              // 拦截所有
                .excludePathPatterns(                // 但排除这些
                        "/auth/login",               // 登录接口
                        "/swagger-ui/**",            // 接口文档
                        "/v3/api-docs/**",           // 文档数据
                        "/error"                     // 错误页
                );
    }
}