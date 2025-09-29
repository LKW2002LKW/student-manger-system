package com.example.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.entity.Score;
import com.example.student.entity.Student;
import com.example.student.entity.Course;
import com.example.student.mapper.ScoreMapper;
import com.example.student.service.ScoreService;
import com.example.student.service.StudentService;
import com.example.student.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 成绩服务实现类
 */
@Service
public class ScoreServiceImpl extends ServiceImpl<ScoreMapper, Score> implements ScoreService {

    private final StudentService studentService;
    private final CourseService courseService;

    public ScoreServiceImpl(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * 分页查询成绩列表（包含学生和课程信息）
     * @param current 当前页
     * @param size 每页大小
     * @param studentName 学生姓名（可选）
     * @param courseName 课程名称（可选）
     * @return 分页结果
     */
    @Override
    public Page<Score> pageScoreList(long current, long size, String studentName, String courseName) {
        Page<Score> page = new Page<>(current, size);
        return baseMapper.pageScoreList(page, studentName, courseName);
    }

    /**
     * 根据学生ID查询成绩（含课程信息）
     * @param studentId 学生ID
     * @return 成绩列表
     */
    @Override
    public List<Score> getScoresByStudentId(Integer studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    /**
     * 根据课程ID查询成绩（含学生信息）
     * @param courseId 课程ID
     * @return 成绩列表
     */
    @Override
    public List<Score> getScoresByCourseId(Integer courseId) {
        return baseMapper.selectByCourseId(courseId);
    }

    /**
     * 保存或更新成绩信息
     * @param score 成绩信息
     * @return 是否成功
     */
    @Override
    @Transactional
    public boolean saveOrUpdateScore(Score score) {
        return saveOrUpdate(score);
    }

    @Override
    public List<Integer> listYears() {
        // 从数据库获取去重后的学年列表
        List<Object> yearObjects = baseMapper.selectObjs(
            new LambdaQueryWrapper<Score>()
                .select(Score::getYear)
                .groupBy(Score::getYear)
                .orderByAsc(Score::getYear)
        );
        
        // 转换为Integer列表
        return yearObjects.stream()
                .map(obj -> Integer.valueOf(obj.toString()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Score> listScoresForRanking(Integer courseId, Integer year, Integer semester) {
        LambdaQueryWrapper<Score> queryWrapper = new LambdaQueryWrapper<>();
        
        // 添加过滤条件
        if (courseId != null) {
            queryWrapper.eq(Score::getCourseId, courseId);
        }
        
        if (year != null) {
            queryWrapper.eq(Score::getYear, year);
        }
        
        if (semester != null) {
            queryWrapper.eq(Score::getSemester, semester);
        }
        
        // 按成绩降序排序
        queryWrapper.orderByDesc(Score::getScore);
        
        // 查询并加载学生和课程信息
        List<Score> scores = this.list(queryWrapper);
        
        // 加载关联实体
        for (Score score : scores) {
            // 加载学生信息
            if (score.getStudentId() != null) {
                Student student = studentService.getById(score.getStudentId());
                score.setStudent(student);
            }
            
            // 加载课程信息
            if (score.getCourseId() != null) {
                Course course = courseService.getById(score.getCourseId());
                score.setCourse(course);
            }
        }
        
        return scores;
    }
} 