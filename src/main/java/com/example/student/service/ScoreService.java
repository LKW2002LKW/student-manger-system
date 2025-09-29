package com.example.student.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.entity.Score;

import java.util.List;

/**
 * 成绩服务接口
 */
public interface ScoreService extends IService<Score> {
    
    /**
     * 分页查询成绩列表（包含学生和课程信息）
     * @param current 当前页
     * @param size 每页大小
     * @param studentName 学生姓名（可选）
     * @param courseName 课程名称（可选）
     * @return 分页结果
     */
    Page<Score> pageScoreList(long current, long size, String studentName, String courseName);
    
    /**
     * 根据学生ID查询成绩（含课程信息）
     * @param studentId 学生ID
     * @return 成绩列表
     */
    List<Score> getScoresByStudentId(Integer studentId);
    
    /**
     * 根据课程ID查询成绩（含学生信息）
     * @param courseId 课程ID
     * @return 成绩列表
     */
    List<Score> getScoresByCourseId(Integer courseId);
    
    /**
     * 保存或更新成绩信息
     * @param score 成绩信息
     * @return 是否成功
     */
    boolean saveOrUpdateScore(Score score);
    
    /**
     * 获取所有学年（去重）
     * @return 学年列表
     */
    List<Integer> listYears();
    
    /**
     * 获取成绩排行榜数据
     * @param courseId 课程ID（可选）
     * @param year 学年（可选）
     * @param semester 学期（可选）
     * @return 按成绩排序的成绩列表
     */
    List<Score> listScoresForRanking(Integer courseId, Integer year, Integer semester);
}