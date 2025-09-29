package com.example.student.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.entity.Course;
import com.example.student.entity.Score;
import com.example.student.entity.Student;
import com.example.student.service.CourseService;
import com.example.student.service.ScoreService;
import com.example.student.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * 成绩控制器
 */
@Controller
@RequestMapping("/scores")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private CourseService courseService;

    /**
     * 分页查询成绩列表
     */
    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") long page,
                       @RequestParam(defaultValue = "10") long size,
                       @RequestParam(required = false) String studentName,
                       @RequestParam(required = false) String courseName,
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        // 分页查询
        Page<Score> pageResult = scoreService.pageScoreList(page, size, studentName, courseName);
        
        model.addAttribute("page", pageResult);
        model.addAttribute("studentName", studentName);
        model.addAttribute("courseName", courseName);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "scores");
        
        return "score/list";
    }

    /**
     * 显示成绩表单（添加/编辑）
     */
    @GetMapping("/form")
    public String form(@RequestParam(required = false) Integer id, 
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        Score score = new Score();
        if (id != null) {
            score = scoreService.getById(id);
        }
        
        // 获取所有学生和课程供选择
        List<Student> students = studentService.list();
        List<Course> courses = courseService.list();
        
        model.addAttribute("score", score);
        model.addAttribute("students", students);
        model.addAttribute("courses", courses);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "scores");
        
        return "score/form";
    }

    /**
     * 保存成绩（添加/编辑）
     */
    @PostMapping("/save")
    public String save(Score score, RedirectAttributes redirectAttributes, HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        boolean success = scoreService.saveOrUpdateScore(score);
        
        if (success) {
            redirectAttributes.addFlashAttribute("message", "保存成功");
        } else {
            redirectAttributes.addFlashAttribute("error", "保存失败");
        }
        
        return "redirect:/scores";
    }

    /**
     * 删除成绩
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, 
                         RedirectAttributes redirectAttributes,
                         HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        boolean success = scoreService.removeById(id);
        
        if (success) {
            redirectAttributes.addFlashAttribute("message", "删除成功");
        } else {
            redirectAttributes.addFlashAttribute("error", "删除失败");
        }
        
        return "redirect:/scores";
    }
    
    /**
     * 查看学生的所有成绩
     */
    @GetMapping("/student/{studentId}")
    public String studentScores(@PathVariable Integer studentId, Model model, HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        Student student = studentService.getById(studentId);
        if (student == null) {
            return "redirect:/students";
        }
        
        List<Score> scores = scoreService.getScoresByStudentId(studentId);
        
        model.addAttribute("student", student);
        model.addAttribute("scores", scores);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "students");
        
        return "score/student_scores";
    }
    
    /**
     * 查看课程的所有成绩
     */
    @GetMapping("/course/{courseId}")
    public String courseScores(@PathVariable Integer courseId, Model model, HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        Course course = courseService.getById(courseId);
        if (course == null) {
            return "redirect:/courses";
        }
        
        List<Score> scores = scoreService.getScoresByCourseId(courseId);
        
        model.addAttribute("course", course);
        model.addAttribute("scores", scores);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "courses");
        
        return "score/course_scores";
    }

    /**
     * 成绩排行榜
     */
    @GetMapping("/rank")
    public String rank(@RequestParam(required = false) Integer courseId,
                       @RequestParam(required = false) Integer year,
                       @RequestParam(required = false) Integer semester,
                       Model model,
                       HttpSession session) {
        // 检查用户是否登录
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        // 获取所有课程供选择
        List<Course> courseList = courseService.list();
        model.addAttribute("courseList", courseList);
        
        // 获取所有学年供选择（从成绩表中提取去重后的学年）
        List<Integer> yearList = scoreService.listYears();
        model.addAttribute("yearList", yearList);
        
        // 构建查询条件并获取成绩列表
        List<Score> scores = scoreService.listScoresForRanking(courseId, year, semester);
        
        // 计算统计数据
        double avgScore = 0;
        double maxScore = 0;
        double minScore = 0;
        
        if (!scores.isEmpty()) {
            // 平均分
            avgScore = scores.stream().mapToDouble(Score::getScore).average().orElse(0);
            // 最高分
            maxScore = scores.stream().mapToDouble(Score::getScore).max().orElse(0);
            // 最低分
            minScore = scores.stream().mapToDouble(Score::getScore).min().orElse(0);
        }
        
        // 如果指定了课程，查询课程详情
        Course selectedCourse = null;
        if (courseId != null) {
            selectedCourse = courseService.getById(courseId);
        }
        
        // 添加到模型
        model.addAttribute("scores", scores);
        model.addAttribute("avgScore", avgScore);
        model.addAttribute("maxScore", maxScore);
        model.addAttribute("minScore", minScore);
        model.addAttribute("courseId", courseId);
        model.addAttribute("year", year);
        model.addAttribute("semester", semester);
        model.addAttribute("selectedCourse", selectedCourse);
        
        // 添加当前页面标记
        model.addAttribute("currentPage", "score_rank");
        
        return "score/rank";
    }
} 