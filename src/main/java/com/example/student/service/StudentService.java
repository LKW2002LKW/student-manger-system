package com.example.student.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.entity.Student;

/**
 * 学生服务接口
 */
public interface StudentService extends IService<Student> {
    
    /**
     * 分页查询学生列表（简单查询）
     * @param current 当前页
     * @param size 每页大小
     * @param name 学生姓名（可选）
     * @return 分页结果
     */
    Page<Student> pageList(long current, long size, String name);
    
    /**
     * 分页查询学生列表（高级查询）
     * @param current 当前页
     * @param size 每页大小
     * @param name 学生姓名（可选）
     * @param studentNo 学号（可选）
     * @param major 专业（可选）
     * @return 分页结果
     */
    Page<Student> pageList(long current, long size, String name, String studentNo, String major);
    
    /**
     * 根据学号查询学生
     * @param studentNo 学号
     * @return 学生信息
     */
    Student getByStudentNo(String studentNo);
} 