package com.example.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.entity.Student;
import com.example.student.mapper.StudentMapper;
import com.example.student.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 学生服务实现类
 */
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    /**
     * 分页查询学生列表（简单查询）
     * @param current 当前页
     * @param size 每页大小
     * @param name 学生姓名（可选）
     * @return 分页结果
     */
    @Override
    public Page<Student> pageList(long current, long size, String name) {
        // 调用高级查询方法，只传入姓名参数
        return pageList(current, size, name, null, null);
    }

    /**
     * 分页查询学生列表（高级查询）
     * @param current 当前页
     * @param size 每页大小
     * @param name 学生姓名（可选）
     * @param studentNo 学号（可选）
     * @param major 专业（可选）
     * @return 分页结果
     */
    @Override
    public Page<Student> pageList(long current, long size, String name, String studentNo, String major) {
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        
        // 添加搜索条件
        if (StringUtils.hasText(name)) {
            queryWrapper.like(Student::getName, name);
        }
        
        if (StringUtils.hasText(studentNo)) {
            queryWrapper.like(Student::getStudentNo, studentNo);
        }
        
        if (StringUtils.hasText(major)) {
            queryWrapper.like(Student::getMajor, major);
        }
        
        // 按ID升序排序
        queryWrapper.orderByAsc(Student::getId);
        
        // 分页查询
        return this.page(new Page<>(current, size), queryWrapper);
    }
    
    /**
     * 根据学号查询学生
     * @param studentNo 学号
     * @return 学生信息
     */
    @Override
    public Student getByStudentNo(String studentNo) {
        if (!StringUtils.hasText(studentNo)) {
            return null;
        }
        
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getStudentNo, studentNo);
        
        return getOne(wrapper);
    }
} 