package com.example.student.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 全局异常处理
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    /**
     * 处理数据完整性异常（如外键约束、唯一约束等）
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrityViolationException(DataIntegrityViolationException e, 
                                                        HttpServletRequest request,
                                                        RedirectAttributes redirectAttributes) {
        logger.error("数据完整性异常: {}", e.getMessage());
        
        // 判断异常类型并给出友好提示
        String errorMessage = "数据操作失败，请检查输入数据是否合规";
        
        if (e.getMessage().contains("foreign key constraint")) {
            errorMessage = "该记录已被其他数据引用，无法删除";
        } else if (e.getMessage().contains("Duplicate entry") && e.getMessage().contains("student_no")) {
            errorMessage = "学号已存在，请使用其他学号";
        } else if (e.getMessage().contains("Duplicate entry")) {
            errorMessage = "记录已存在，请检查唯一字段";
        }
        
        redirectAttributes.addFlashAttribute("error", errorMessage);
        
        // 重定向到来源页面或默认首页
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/");
    }
    
    /**
     * 处理其他未捕获的异常
     */
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, 
                                  HttpServletRequest request,
                                  RedirectAttributes redirectAttributes) {
        logger.error("系统异常: {}", e.getMessage(), e);
        
        redirectAttributes.addFlashAttribute("error", "系统发生错误，请联系管理员");
        
        // 重定向到来源页面或默认首页
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/");
    }
} 