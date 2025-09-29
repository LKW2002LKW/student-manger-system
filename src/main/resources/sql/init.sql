-- 创建数据库
CREATE DATABASE IF NOT EXISTS `student_system` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE `student_system`;

-- 创建用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建学生表
CREATE TABLE IF NOT EXISTS `student` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '学生ID',
    `student_no` VARCHAR(20) NOT NULL UNIQUE COMMENT '学号',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` TINYINT(1) DEFAULT 0 COMMENT '性别：0-男，1-女',
    `age` INT COMMENT '年龄',
    `major` VARCHAR(100) COMMENT '专业',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- 创建课程表
CREATE TABLE IF NOT EXISTS `course` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '课程ID',
    `name` VARCHAR(100) NOT NULL COMMENT '课程名称',
    `credit` FLOAT DEFAULT 0 COMMENT '学分',
    `description` VARCHAR(500) COMMENT '课程描述',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 创建成绩表
CREATE TABLE IF NOT EXISTS `score` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '成绩ID',
    `student_id` INT NOT NULL COMMENT '学生ID',
    `course_id` INT NOT NULL COMMENT '课程ID',
    `score` FLOAT COMMENT '分数',
    `year` INT COMMENT '学年',
    `semester` TINYINT(1) DEFAULT 1 COMMENT '学期：1-上学期，2-下学期',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`student_id`) REFERENCES `student` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (`course_id`) REFERENCES `course` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
    UNIQUE KEY `uk_student_course` (`student_id`, `course_id`, `year`, `semester`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成绩表';

-- 初始化测试数据
INSERT INTO `user` (`username`, `password`) VALUES ('admin', '123456');

INSERT INTO `student` (`student_no`, `name`, `gender`, `age`, `major`) VALUES 
('2024001', '张三', 0, 20, '计算机科学与技术'),
('2024002', '李四', 0, 21, '软件工程'),
('2024003', '王五', 0, 22, '人工智能'),
('2024004', '赵六', 1, 19, '数据科学'),
('2024005', '钱七', 1, 20, '网络工程'),
('2024006', '孙八', 0, 21, '信息安全');

-- 初始化课程数据
INSERT INTO `course` (`name`, `credit`, `description`) VALUES 
('Java程序设计', 4.0, 'Java语言基础、面向对象编程、集合框架等内容'),
('数据库原理', 3.0, '关系型数据库设计理论与实践'),
('Web前端开发', 3.0, 'HTML, CSS, JavaScript基础与进阶'),
('操作系统', 4.0, '计算机操作系统原理与设计'),
('数据结构与算法', 4.0, '基本数据结构与算法设计分析'),
('软件工程', 3.5, '软件开发生命周期、敏捷开发方法'),
('计算机网络', 3.5, '网络体系结构、协议分析与应用'),
('人工智能导论', 4.0, 'AI基本概念、机器学习与深度学习入门');

-- 初始化成绩数据
INSERT INTO `score` (`student_id`, `course_id`, `score`, `year`, `semester`) VALUES 
(1, 1, 85.5, 2024, 1),
(1, 2, 92.0, 2024, 1),
(1, 3, 78.5, 2024, 2),
(2, 1, 88.0, 2024, 1),
(2, 4, 90.5, 2024, 2),
(3, 2, 85.0, 2024, 1),
(3, 5, 94.5, 2024, 2),
(4, 3, 89.0, 2024, 1),
(4, 5, 92.5, 2024, 2),
(5, 6, 87.0, 2024, 1),
(5, 7, 93.0, 2024, 2),
(6, 8, 96.5, 2024, 1),
(6, 1, 85.0, 2024, 2);

-- 添加更多成绩数据做统计展示
INSERT INTO `score` (`student_id`, `course_id`, `score`, `year`, `semester`) VALUES 
(1, 4, 76.0, 2024, 2),
(2, 2, 95.0, 2024, 1),
(2, 3, 82.5, 2024, 2),
(3, 1, 88.5, 2024, 1),
(3, 3, 91.0, 2024, 1),
(4, 1, 79.5, 2024, 1),
(4, 2, 86.0, 2024, 1),
(5, 3, 90.0, 2024, 2),
(5, 5, 88.5, 2024, 1),
(6, 4, 92.0, 2024, 2),
(6, 7, 89.5, 2024, 1); 