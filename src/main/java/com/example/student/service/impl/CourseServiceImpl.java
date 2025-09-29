package com.example.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.entity.Course;
import com.example.student.mapper.CourseMapper;
import com.example.student.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 课程服务实现类
 */
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

    /**
     * 分页查询课程列表
     * @param current 当前页
     * @param size 每页大小
     * @param name 课程名称（可选）
     * @return 分页结果
     */
    @Override
    public Page<Course> pageList(long current, long size, String name) {
        Page<Course> page = new Page<>(current, size);
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        
        // 如果提供了课程名称，添加查询条件
        if (StringUtils.hasText(name)) {
            wrapper.like(Course::getName, name);
        }
        
        // 按ID升序排序
        wrapper.orderByAsc(Course::getId);
        
        return page(page, wrapper);
    }
} 