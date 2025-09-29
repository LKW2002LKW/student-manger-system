package com.example.student.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web配置类
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * 添加拦截器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/students/**")
                .excludePathPatterns("/login", "/", "/css/**", "/js/**", "/images/**");
    }

    /**
     * 登录拦截器
     */
    public static class LoginInterceptor implements HandlerInterceptor {
        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
            HttpSession session = request.getSession();
            
            // 检查用户是否已登录
            if (session.getAttribute("user") == null) {
                // 未登录，重定向到登录页
                response.sendRedirect("/login");
                return false;
            }
            
            // 已登录，放行
            return true;
        }
    }
} 