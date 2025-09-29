package com.example.student.entity;

import com.baomidou.mybatisplus.annotation.*;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 成绩实体类
 */
@Data
@TableName("score")
public class Score {

    /**
     * 成绩ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 学生ID
     */
    private Integer studentId;

    /**
     * 课程ID
     */
    private Integer courseId;

    /**
     * 分数
     */
    private Float score;
    
    /**
     * 学年
     */
    private String year;
    
    /**
     * 学期（1-上学期，2-下学期）
     */
    private Integer semester;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    /**
     * 关联学生对象（非数据库字段）
     */
    @TableField(exist = false)
    private Student student;
    
    /**
     * 关联课程对象（非数据库字段）
     */
    @TableField(exist = false)
    private Course course;
} 