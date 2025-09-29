package com.example.student.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.entity.Course;
import com.example.student.service.CourseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 课程控制器
 */
@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * 分页查询课程列表
     */
    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") long page,
                       @RequestParam(defaultValue = "10") long size,
                       @RequestParam(required = false) String name,
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        // 分页查询
        Page<Course> pageResult = courseService.pageList(page, size, name);
        
        model.addAttribute("page", pageResult);
        model.addAttribute("name", name);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "courses");
        
        return "course/list";
    }

    /**
     * 显示课程表单（添加/编辑）
     */
    @GetMapping("/form")
    public String form(@RequestParam(required = false) Integer id, 
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        Course course = new Course();
        if (id != null) {
            course = courseService.getById(id);
        }
        
        model.addAttribute("course", course);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "courses");
        
        return "course/form";
    }

    /**
     * 保存课程（添加/编辑）
     */
    @PostMapping("/save")
    public String save(Course course, RedirectAttributes redirectAttributes, HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        boolean success = courseService.saveOrUpdate(course);
        
        if (success) {
            redirectAttributes.addFlashAttribute("message", "保存成功");
        } else {
            redirectAttributes.addFlashAttribute("error", "保存失败");
        }
        
        return "redirect:/courses";
    }

    /**
     * 删除课程
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, 
                         RedirectAttributes redirectAttributes,
                         HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        boolean success = courseService.removeById(id);
        
        if (success) {
            redirectAttributes.addFlashAttribute("message", "删除成功");
        } else {
            redirectAttributes.addFlashAttribute("error", "删除失败");
        }
        
        return "redirect:/courses";
    }
} 