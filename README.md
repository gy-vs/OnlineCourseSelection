# 在线选课系统

基于 Spring Boot 3 + Vue 3 + MySQL 8 的在线选课系统，支持学生选课和教师管理课程。

## How to Run

### 方式一：Docker 一键启动

环境要求：Docker & Docker Compose

```bash
# 启动所有服务（首次构建约 3-5 分钟）
docker-compose up --build

# 停止服务
docker-compose down
```

启动完成后访问：http://localhost:8081

### 方式二：本地运行

#### 环境要求

- JDK 17+
- Maven 3.8+
- Node.js 18+（含 npm）
- MySQL 8.0

#### 1. 初始化数据库

docker-compose up --build mysql


> 表结构和初始数据由 Spring Boot 启动时自动执行（`schema.sql` / `data.sql`），无需手动导入。

#### 2. 启动后端

```bash
cd backend

# 默认连接 localhost:3306，用户名 root，密码 root123456
# 如需修改，可通过环境变量覆盖：
#   MYSQL_HOST / MYSQL_PORT / MYSQL_DB / MYSQL_USER / MYSQL_PASSWORD

mvn spring-boot:run
```

后端启动后 API 地址：http://localhost:8080

#### 3. 启动前端

```bash
cd frontend-admin

npm install

npm run dev
```

前端启动后访问：http://localhost:8081（已配置代理转发 `/api` 到后端 8080 端口）

## Services

| 服务 | 端口 | 说明 |
|------|------|------|
| frontend | 8081 | 前端页面（Nginx） |
| backend | 8080 | 后端 API（Spring Boot） |
| mysql | 3307 → 3306 | MySQL 数据库 |

## 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 学生 | student1 | 123456 |
| 学生 | student2 | 123456 |
| 教师 | teacher1 | 123456 |

### 项目简介

基于 Spring Boot 3 + Vue 3 + MySQL 8 的在线选课系统，支持学生选课和教师管理课程。

### 项目结构

```
├── backend/                              # 后端 (Spring Boot 3 + MyBatis-Plus)
│   ├── Dockerfile                        # 后端 Docker 构建文件
│   ├── pom.xml                           # Maven 依赖配置
│   └── src/main/
│       ├── java/com/course/
│       │   ├── CourseApplication.java    # Spring Boot 启动类
│       │   ├── common/
│       │   │   └── Result.java           # 统一返回结果封装
│       │   ├── config/
│       │   │   └── CorsConfig.java       # CORS 跨域配置
│       │   ├── controller/               # 控制器层
│       │   │   ├── AuthController.java   #   登录认证
│       │   │   └── CourseController.java #   课程相关接口
│       │   ├── dto/                      # 请求对象
│       │   │   ├── CourseAddRequest.java  #   添加课程请求
│       │   │   └── LoginRequest.java     #   登录请求
│       │   ├── entity/                   # 数据库实体
│       │   │   ├── Course.java
│       │   │   ├── StudentCourse.java
│       │   │   └── User.java
│       │   ├── exception/
│       │   │   └── GlobalExceptionHandler.java  # 全局异常处理
│       │   ├── mapper/                   # 数据访问层 (MyBatis-Plus)
│       │   │   ├── CourseMapper.java
│       │   │   ├── StudentCourseMapper.java
│       │   │   └── UserMapper.java
│       │   └── service/                  # 业务逻辑层
│       │       ├── CourseService.java
│       │       ├── UserService.java
│       │       └── impl/                 #   接口实现
│       │           ├── CourseServiceImpl.java
│       │           └── UserServiceImpl.java
│       └── resources/
│           ├── application.yml           # 应用配置
│           ├── schema.sql                # 建表语句
│           └── data.sql                  # 初始数据
├── frontend-admin/                       # 前端 (Vue 3 + Element Plus + Pinia)
│   ├── Dockerfile                        # 前端 Docker 构建文件
│   ├── index.html                        # 入口 HTML
│   ├── nginx.conf                        # Nginx 配置（反向代理）
│   ├── package.json                      # npm 依赖配置
│   ├── vite.config.js                    # Vite 构建配置
│   └── src/
│       ├── App.vue                       # 根组件
│       ├── main.js                       # 应用入口
│       ├── api/                          # 接口请求封装
│       │   ├── request.js                #   Axios 实例
│       │   ├── auth.js                   #   登录接口
│       │   └── course.js                 #   课程接口
│       ├── components/
│       │   └── AppLayout.vue             # 公共布局组件
│       ├── router/
│       │   └── index.js                  # 路由配置（含路由守卫）
│       ├── store/
│       │   └── user.js                   # Pinia 用户状态管理
│       ├── styles/
│       │   └── global.scss               # 全局样式
│       └── views/                        # 页面组件
│           ├── Login.vue                 #   登录页
│           ├── student/                  #   学生端页面
│           │   ├── AvailableCourses.vue  #     可选课程
│           │   └── SelectedCourses.vue   #     已选课程
│           └── teacher/                  #   教师端页面
│               ├── CourseList.vue        #     课程列表
│               └── AddCourse.vue         #     添加课程
├── docs/
│   └── project_design.md                 # 设计文档 (架构图、ER图、接口清单)
├── docker-compose.yml                    # Docker 编排
├── .gitignore
└── README.md
```

### 技术栈

| 层级 | 技术 |
|------|------|
| 前端 | Vue 3 + Vue Router + Pinia + Element Plus + Axios |
| 后端 | Spring Boot 3.2 + MyBatis-Plus 3.5 + Lombok |
| 数据库 | MySQL 8.0 |
| 构建工具 | Vite 5 / Maven |
| 部署 | Docker + Nginx 反向代理 |

### 功能说明

#### 学生端
- 查看可选课程列表（排除已选课程和已满课程）
- 一键选课
- 查看已选课程

#### 教师端
- 查看所有课程列表
- 添加新课程（课程编号、名称、学分、上课时间、地点、限制人数）

#### 系统特性
- 角色区分登录（学生/教师）
- 选课人数限制与实时更新
- 统一 API 响应格式
- 全局异常处理
- CORS 跨域支持
