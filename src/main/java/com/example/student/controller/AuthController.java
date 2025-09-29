package com.example.student.controller;

import com.example.student.entity.User;
import com.example.student.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 认证控制器
 */
@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    /**
     * 访问登录页
     */
    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        // 如果用户已登录，重定向到首页
        if (session.getAttribute("user") != null) {
            return "redirect:/index";
        }
        return "login";
    }

    /**
     * 登录处理
     */
    @PostMapping("/login")
    public String login(@RequestParam String username, 
                        @RequestParam String password, 
                        HttpSession session, 
                        Model model) {
        User user = userService.login(username, password);
        
        if (user != null) {
            // 登录成功，保存用户信息到会话
            session.setAttribute("user", user);
            // 重定向到首页
            return "redirect:/index";
        } else {
            // 登录失败，返回错误信息
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }
    }

    /**
     * 登出处理
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 清除会话
        session.invalidate();
        // 重定向到登录页
        return "redirect:/login";
    }
} 