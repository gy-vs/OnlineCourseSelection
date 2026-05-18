# 在线选课系统 - 项目设计文档

## 系统架构

```mermaid
flowchart TD
    A[浏览器] -->|HTTP 8081| B[Nginx 反向代理]
    B -->|/api/*| C[Spring Boot 后端 :8080]
    B -->|静态资源| D[Vue 3 前端]
    C -->|JDBC| E[(MySQL 8.0)]

    subgraph Frontend
        D --> F[Login 登录页]
        D --> G[学生端]
        D --> H[教师端]
        G --> G1[可选课程列表]
        G --> G2[已选课程查询]
        H --> H1[课程浏览]
        H --> H2[添加新课程]
    end

    subgraph Backend
        C --> I[AuthController]
        C --> J[CourseController]
        I --> K[UserService]
        J --> L[CourseService]
        K --> M[UserMapper]
        L --> N[CourseMapper]
        L --> O[StudentCourseMapper]
    end
```

## ER 图

```mermaid
erDiagram
    SYS_USER {
        bigint id PK "主键"
        varchar username "用户名"
        varchar password "密码"
        varchar role "角色(STUDENT/TEACHER)"
        varchar name "姓名"
        datetime created_time "创建时间"
    }

    COURSE {
        bigint id PK "主键"
        varchar course_code "课程编号"
        varchar course_name "课程名称"
        varchar teacher_name "授课老师"
        int credits "学分"
        varchar class_time "上课时间"
        varchar class_location "上课地点"
        int max_students "限制人数"
        int current_students "已选人数"
        datetime created_time "创建时间"
    }

    STUDENT_COURSE {
        bigint id PK "主键"
        bigint student_id FK "学生ID"
        bigint course_id FK "课程ID"
        datetime created_time "选课时间"
    }

    SYS_USER ||--o{ STUDENT_COURSE : "学生选课"
    COURSE ||--o{ STUDENT_COURSE : "被选择"
```

## 接口清单

### AuthController（/api/auth）

| 方法 | 路径 | 说明 | 请求参数 |
|------|------|------|----------|
| POST | /login | 用户登录 | username, password, role |

### CourseController（/api/courses）

| 方法 | 路径 | 说明 | 请求参数 |
|------|------|------|----------|
| GET | /available | 获取学生可选课程 | studentId |
| GET | /selected | 获取学生已选课程 | studentId |
| POST | /select/{courseId} | 学生选课 | studentId, courseId |
| GET | /all | 获取所有课程(教师) | - |
| POST | /add | 添加新课程(教师) | CourseAddRequest |

## UI/UX 规范

| 项目 | 规范 |
|------|------|
| 主色调 | #667eea (蓝紫色渐变) |
| 辅助色 | #764ba2 |
| 背景色 | #f0f2f5 |
| 卡片背景 | #ffffff |
| 文字主色 | #303133 |
| 文字次色 | #909399 |
| 圆角 | 8px / 12px |
| 间距 | 8px / 16px / 24px / 32px |
| 字体 | PingFang SC, Microsoft YaHei |
