package com.example.student.controller;

import com.example.student.service.CourseService;
import com.example.student.service.ScoreService;
import com.example.student.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 */
@Controller
public class IndexController {

    @Autowired
    private StudentService studentService;
    
    @Autowired
    private CourseService courseService;
    
    @Autowired
    private ScoreService scoreService;

    /**
     * 系统首页，显示概览数据
     */
    @GetMapping({"/", "/index"})
    public String index(Model model, HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        // 获取统计数据
        long studentCount = studentService.count();
        long courseCount = courseService.count();
        long scoreCount = scoreService.count();
        
        model.addAttribute("studentCount", studentCount);
        model.addAttribute("courseCount", courseCount);
        model.addAttribute("scoreCount", scoreCount);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "index");
        
        return "index";
    }
} 