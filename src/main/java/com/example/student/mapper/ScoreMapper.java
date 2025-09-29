package com.example.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.entity.Score;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 成绩 Mapper 接口
 */
@Mapper
public interface ScoreMapper extends BaseMapper<Score> {
    
    /**
     * 分页查询成绩列表（带学生和课程信息）
     * @param page 分页参数
     * @param studentName 学生名称（可选）
     * @param courseName 课程名称（可选）
     * @return 分页结果
     */
    Page<Score> pageScoreList(Page<Score> page, @Param("studentName") String studentName, @Param("courseName") String courseName);
    
    /**
     * 根据学生ID查询该学生所有成绩（带课程信息）
     * @param studentId 学生ID
     * @return 成绩列表
     */
    List<Score> selectByStudentId(@Param("studentId") Integer studentId);
    
    /**
     * 根据课程ID查询该课程所有成绩（带学生信息）
     * @param courseId 课程ID
     * @return 成绩列表
     */
    List<Score> selectByCourseId(@Param("courseId") Integer courseId);
} 