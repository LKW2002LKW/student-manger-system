package com.example.student.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 学生控制器
 */
@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 分页查询学生列表
     */
    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") long page,
                       @RequestParam(defaultValue = "10") long size,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) String studentNo,
                       @RequestParam(required = false) String major,
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        // 分页查询
        Page<Student> pageResult = studentService.pageList(page, size, name, studentNo, major);
        
        model.addAttribute("page", pageResult);
        model.addAttribute("name", name);
        model.addAttribute("studentNo", studentNo);
        model.addAttribute("major", major);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "students");
        
        return "student/list";
    }

    /**
     * 显示学生表单（添加/编辑）
     */
    @GetMapping("/form")
    public String form(@RequestParam(required = false) Integer id, 
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        Student student = new Student();
        if (id != null) {
            student = studentService.getById(id);
        }
        
        model.addAttribute("student", student);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "students");
        
        return "student/form";
    }

    /**
     * 保存学生（添加/编辑）
     */
    @PostMapping("/save")
    public String save(Student student, RedirectAttributes redirectAttributes, HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        boolean success = studentService.saveOrUpdate(student);
        
        if (success) {
            redirectAttributes.addFlashAttribute("message", "保存成功");
        } else {
            redirectAttributes.addFlashAttribute("error", "保存失败");
        }
        
        return "redirect:/students";
    }

    /**
     * 删除学生
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, 
                         RedirectAttributes redirectAttributes,
                         HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        boolean success = studentService.removeById(id);
        
        if (success) {
            redirectAttributes.addFlashAttribute("message", "删除成功");
        } else {
            redirectAttributes.addFlashAttribute("error", "删除失败");
        }
        
        return "redirect:/students";
    }
} 