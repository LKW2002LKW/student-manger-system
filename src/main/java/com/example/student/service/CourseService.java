package com.example.student.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.entity.Course;

/**
 * 课程服务接口
 */
public interface CourseService extends IService<Course> {
    
    /**
     * 分页查询课程列表
     * @param current 当前页
     * @param size 每页大小
     * @param name 课程名称（可选）
     * @return 分页结果
     */
    Page<Course> pageList(long current, long size, String name);
} 