# 课程1: 项目介绍与环境搭建

## 📋 课程目标

- 了解个人博客系统的功能需求
- 掌握开发环境的搭建
- 理解项目的整体架构
- 学会使用Maven创建Spring Boot项目

## 🎯 学习内容

### 1. 项目介绍

#### 1.1 功能概述

我们要开发的个人博客系统具有以下核心功能：

- **文章管理**: 创建、编辑、删除、发布文章
- **文章展示**: 浏览已发布的文章列表
- **文章搜索**: 根据关键词搜索文章
- **分页功能**: 支持文章列表分页显示
- **草稿功能**: 支持保存草稿，稍后发布

#### 1.2 技术架构

本项目采用经典的三层架构模式：

```
┌─────────────────────────────────────┐
│           前端层 (Frontend)          │
│        HTML/CSS/JavaScript          │
└─────────────────────────────────────┘
                    │
                    │ HTTP请求
                    ▼
┌─────────────────────────────────────┐
│          控制层 (Controller)         │
│         处理HTTP请求和响应           │
└─────────────────────────────────────┘
                    │
                    │ 业务调用
                    ▼
┌─────────────────────────────────────┐
│          业务层 (Service)            │
│         处理业务逻辑和事务           │
└─────────────────────────────────────┘
                    │
                    │ 数据访问
                    ▼
┌─────────────────────────────────────┐
│         数据层 (Repository)          │
│         数据库操作和持久化           │
└─────────────────────────────────────┘
                    │
                    │ SQL操作
                    ▼
┌─────────────────────────────────────┐
│            数据库 (H2/MySQL)        │
│           存储文章和相关数据         │
└─────────────────────────────────────┘
```

#### 1.3 技术栈

- **后端框架**: Spring Boot 2.7.x
- **数据访问**: Spring Data JPA
- **数据库**: H2 (开发) / MySQL (生产)
- **构建工具**: Maven
- **开发工具**: IntelliJ IDEA / VS Code
- **版本控制**: Git

### 2. 环境搭建

#### 2.1 必需软件

1. **Java Development Kit (JDK)**
   - 版本: JDK 8 或更高版本 (推荐 JDK 11)
   - 下载地址: https://adoptium.net/

2. **集成开发环境 (IDE)**
   - IntelliJ IDEA Community Edition (推荐)
   - 或 Visual Studio Code + Java Extension Pack

3. **Maven**
   - 版本: 3.6.0 或更高版本
   - 通常IDE已集成，也可单独安装

4. **Git**
   - 用于版本控制
   - 下载地址: https://git-scm.com/

#### 2.2 环境验证

安装完成后，请验证环境是否正确配置：

```bash
# 检查Java版本
java -version

# 检查Maven版本
mvn -version

# 检查Git版本
git --version
```

### 3. 项目创建

#### 3.1 使用Spring Initializr创建项目

1. 访问 https://start.spring.io/
2. 配置项目信息：
   - Project: Maven Project
   - Language: Java
   - Spring Boot: 2.7.x
   - Group: com.blog
   - Artifact: personal-blog
   - Name: personal-blog
   - Package name: com.blog
   - Packaging: Jar
   - Java: 8 或 11

3. 添加依赖：
   - Spring Web
   - Spring Data JPA
   - H2 Database
   - MySQL Driver

4. 点击 "Generate" 下载项目

#### 3.2 项目结构说明

```
personal-blog/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── blog/
│   │   │           ├── PersonalBlogApplication.java  # 主启动类
│   │   │           ├── controller/                   # 控制层
│   │   │           ├── service/                      # 业务层
│   │   │           ├── repository/                   # 数据访问层
│   │   │           ├── entity/                       # 实体类
│   │   │           ├── dto/                          # 数据传输对象
│   │   │           ├── config/                       # 配置类
│   │   │           └── exception/                    # 异常处理
│   │   └── resources/
│   │       ├── application.yml                       # 配置文件
│   │       └── static/                              # 静态资源
│   └── test/                                        # 测试代码
├── pom.xml                                          # Maven配置
└── README.md                                        # 项目说明
```

### 4. 基础配置

#### 4.1 application.yml 配置

```yaml
# 应用基础配置
spring:
  application:
    name: personal-blog
  
  # 数据源配置 (开发环境使用H2)
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password: 
  
  # H2控制台配置
  h2:
    console:
      enabled: true
      path: /h2-console
  
  # JPA配置
  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        format_sql: true

# 服务器配置
server:
  port: 8080

# 日志配置
logging:
  level:
    com.blog: DEBUG
    org.springframework.web: DEBUG
```

### 5. 运行项目

#### 5.1 启动应用

```bash
# 方式1: 使用Maven
mvn spring-boot:run

# 方式2: 使用IDE
# 右键点击 PersonalBlogApplication.java -> Run

# 方式3: 使用jar包
mvn clean package
java -jar target/personal-blog-0.0.1-SNAPSHOT.jar
```

#### 5.2 验证启动

1. 打开浏览器访问: http://localhost:8080
2. 访问H2控制台: http://localhost:8080/h2-console
3. 查看控制台日志确认无错误

## 🎯 课后练习

1. **环境搭建**: 完成开发环境的安装和配置
2. **项目创建**: 使用Spring Initializr创建一个新的Spring Boot项目
3. **配置修改**: 尝试修改端口号为8081，重新启动项目
4. **H2控制台**: 访问H2数据库控制台，熟悉界面操作

## 📚 扩展阅读

- [Spring Boot官方文档](https://spring.io/projects/spring-boot)
- [Spring Data JPA参考文档](https://spring.io/projects/spring-data-jpa)
- [Maven官方教程](https://maven.apache.org/guides/getting-started/)

## ❓ 常见问题

**Q: 启动时出现端口占用错误怎么办？**
A: 修改application.yml中的server.port配置，或者关闭占用8080端口的其他程序。

**Q: 无法访问H2控制台？**
A: 确认application.yml中h2.console.enabled设置为true，并检查访问路径是否正确。

**Q: Maven依赖下载失败？**
A: 检查网络连接，或配置国内Maven镜像源。

---

**下一课程**: [课程2: Spring Boot基础与核心概念](../课程2-Spring Boot基础/README.md)