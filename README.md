# LeTaste - 智能美食点评系统

LeTaste 是一款基于 Spring Boot 开发的美食点评系统，集成了 AI 智能对话功能，为用户提供菜品查询、点评、推荐等一站式服务。

## 📋 项目简介

LeTaste（乐味）是一个现代化的美食点评平台，用户可以在这里：
- 浏览各种菜品信息
- 对菜品进行评价和打分
- 查看其他用户的评价
- 与 AI 助手交流获取美食推荐

系统采用前后端分离架构，后端提供 RESTful API 接口，支持用户认证、权限管理、AI 对话等功能。

## 🛠️ 技术栈

### 核心框架
- **Spring Boot 4.0.3** - 核心应用框架
- **Java 17** - 开发语言
- **MyBatis-Plus 3.5.15** - ORM 持久层框架
- **MySQL** - 关系型数据库

### AI 功能
- **Spring AI** - AI 功能集成
- **DeepSeek** - 大语言模型服务

### 安全认证
- **JWT (JJWT 0.11.5)** - 令牌认证
- **自定义拦截器** - 登录验证和权限控制

### 其他工具
- **Lombok** - 简化代码
- **SLF4J** - 日志框架

## 🚀 主要功能模块

### 1. 用户模块 (User)
- 用户注册
- 用户登录（JWT 令牌生成）
- 角色管理（admin/user）

### 2. 菜品模块 (Dish)
- 菜品列表查询（支持正序/倒序）
- 菜品添加（仅管理员）
- 菜品删除（仅管理员）
- 菜品状态管理（上架/下架）

### 3. 评论模块 (Review)
- 发表评论
- 查看评论列表
- 删除评论
- 点赞评论

### 4. AI 对话模块 (AI)
- 智能对话聊天
- 流式响应输出
- 上下文记忆功能

## 📁 项目结构

LeTaste/
├── src/main/java/com/itxiaole/letaste/
│   ├── annotation/          # 自定义注解（如：权限控制、日志记录等）
│   ├── config/              # 项目配置类（如：RedisConfig, WebMvcConfig）
│   ├── context/             # 上下文管理（如：ThreadLocal 保存当前用户信息）
│   ├── controller/          # 控制器层（接口定义）
│   │   ├── AiController     # AI 对话相关接口
│   │   ├── DishController   # 菜品管理接口
│   │   ├── ReviewController # 评论管理接口
│   │   └── UserController   # 用户管理接口
│   ├── exception/           # 自定义异常类
│   ├── handler/             # 全局异常处理器及特殊处理器
│   ├── interceptor/         # 拦截器（如：JWT 登录校验）
│   ├── mapper/              # 数据访问层（MyBatis/MyBatis-Plus 接口）
│   ├── pojo/                # 实体类模块
│   │   ├── dto/             # 数据传输对象（接收前端传入的参数）
│   │   ├── vo/              # 视图对象（返回给前端展示的对象）
│   │   ├── Dish.java        # 菜品持久化对象
│   │   ├── Review.java      # 评论持久化对象
│   │   └── User.java        # 用户持久化对象
│   ├── properties/          # 自定义配置属性类（与 application.yml 映射）
│   ├── service/             # 业务逻辑层接口及实现类
│   ├── tool/                # 通用业务工具类
│   └── utils/               # 基础工具类（如：JWT、MD5、日期处理等）
└── src/main/resources/
    └── application.yml      # 全局配置文件
## ⚙️ 配置说明

### 数据库配置
在 `application.yml` 中配置 MySQL 连接：
### AI 配置
配置 DeepSeek API：
### AI 配置
配置 DeepSeek API：
## 🔌 API 接口文档

### 用户接口
- `POST /api/user/register` - 用户注册
- `POST /api/user/login` - 用户登录

### 菜品接口
- `GET /api/dish/list` - 查询所有菜品
- `GET /api/dish/list2` - 倒序查询菜品
- `POST /api/dish/add` - 添加菜品（需 admin 角色）
- `DELETE /api/dish/delete/{id}` - 删除菜品（需 admin 角色）

### 评论接口
- `POST /api/review/add` - 添加评论
- `GET /api/review/list/{dishId}` - 查询菜品评论
- `DELETE /api/review/delete/{id}` - 删除评论
- `PUT /api/review/like` - 点赞评论

### AI 接口
- `GET /api/ai/chat?prompt={消息}&chatId={会话 ID}` - AI 对话（流式响应）

## 🔐 权限说明

系统使用自定义的 `@RequireRole` 注解进行权限控制：
- **user** - 普通用户，可进行基本操作（浏览、评论等）
- **admin** - 管理员，拥有全部权限（菜品管理等）

JWT Token 中包含用户 ID 和角色信息，通过拦截器自动验证。

## 🏃 运行方式

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 启动步骤
1. 克隆项目到本地
2. 修改 `application.yml` 配置文件
3. 运行命令启动：
   
4. 访问地址：`http://localhost:8080`

## 📝 数据库设计

### Dish（菜品表）
- id: 主键自增
- name: 菜品名称
- description: 菜品描述
- price: 价格
- image: 图片 URL
- status: 状态（0-下架，1-正常）
- canteenName: 窗口名称
- canteenLocation: 窗口位置
- score: 评分
- createTime/updateTime: 时间戳

### User（用户表）
- id: 主键自增
- username: 用户名
- password: 密码
- studentId: 学号
- role: 角色（admin/user）

### Review（评论表）
- id: 主键自增
- dishId: 菜品 ID
- userId: 用户 ID
- content: 评论内容
- likes: 点赞数
- createTime: 创建时间

## 🤝 开发者

- **项目作者**: itxiaole
- **项目名称**: LeTaste
- **版本**: 0.0.1-SNAPSHOT

## 📄 许可证

本项目仅供学习和交流使用。

## 🎯 后续规划

- [ ] 完善前端页面
- [ ] 增加菜品分类功能
- [ ] 实现智能推荐算法
- [ ] 添加图片上传功能
- [ ] 优化 AI 对话体验
- [ ] 增加数据统计分析

---
