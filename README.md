# 学生管理系统

基于Spring Boot 3.5.0和MyBatis-Plus 3.5.12开发的学生管理系统，提供学生信息、课程和成绩的管理功能。

## 功能特性

- 用户认证与授权
- 学生信息管理（添加、编辑、删除、查询）
- 课程管理（添加、编辑、删除、查询）
- 成绩管理（录入、编辑、删除、查询）
- 成绩分析（学生成绩单、课程成绩表）
- 成绩排行榜（支持按课程、学年、学期筛选）
- 响应式UI设计，支持多种设备

## 技术栈

- **后端**: Spring Boot 3.5.0, MyBatis-Plus 3.5.12
- **前端**: Thymeleaf, Bootstrap 5
- **数据库**: MySQL 8
- **工具**: Maven

## 快速开始

### 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

### 数据库配置

1. 创建MySQL数据库
2. 修改`application.yml`中的数据库连接信息
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_system?createDatabaseIfNotExist=true
    username: your_username
    password: your_password
```

### 运行项目

1. 克隆项目到本地
2. 配置数据库连接
3. 使用Maven构建并运行项目
```bash
./mvnw spring-boot:run
```
4. 访问 http://localhost:8080
5. 默认用户名/密码: admin/123456

## 数据库设计

系统包含四个主要表：
- `user`: 系统用户表
- `student`: 学生信息表
- `course`: 课程信息表
- `score`: 成绩记录表

可通过`src/main/resources/sql/init.sql`脚本初始化数据库和测试数据。

## 项目结构

```
src/main/java/com/example/student/
├── config/         # 配置类
├── controller/     # 控制器
├── entity/         # 实体类
├── exception/      # 异常处理
├── mapper/         # MyBatis映射器
├── service/        # 业务逻辑服务
│   └── impl/       # 服务实现类
└── StudentApplication.java  # 应用入口

src/main/resources/
├── mapper/         # MyBatis XML映射文件
├── sql/            # SQL脚本文件
├── static/         # 静态资源
├── templates/      # Thymeleaf模板
└── application.yml # 应用配置文件
```

## 开发与扩展

1. 添加新功能时，建议遵循现有的分层结构
2. 实体类添加字段后，确保更新相应的XML映射文件
3. 前端模板位于`templates`目录，按功能模块组织 