package com.cong.config;

import com.cong.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor).addPathPatterns("/**").excludePathPatterns(
                "/", "/toUserLogin", "/adminLogin", "/userLogin", "/toAdminMain", "/toUserMain",
                "/css/**",    // 排除所有CSS文件（如 /css/a.css、/css/sub/b.css 等）
                "/js/**",     // 排除所有JS文件
                "/img/**", // 排除所有图片资源
                "/assets/**"
        );
    }
}