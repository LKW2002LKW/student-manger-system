package com.example.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 学生管理系统应用程序入口
 * 
 * 功能：
 * 1. 用户登录
 * 2. 学生管理
 * 3. 课程管理
 * 4. 成绩管理
 */
@SpringBootApplication
@EnableTransactionManagement
public class StudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
        System.out.println("学生管理系统启动成功，请访问 http://localhost:8080");
    }
} 