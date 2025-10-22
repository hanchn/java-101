# 课程2: Spring Boot基础与核心概念

## 📋 课程目标

- 理解Spring Boot的核心概念和优势
- 掌握Spring Boot的自动配置机制
- 学会使用Spring Boot的核心注解
- 理解依赖注入和控制反转
- 掌握Spring Boot项目的基本结构

## 🎯 学习内容

### 1. Spring Boot简介

#### 1.1 什么是Spring Boot？

Spring Boot是基于Spring框架的快速开发脚手架，它的设计目标是：

- **简化配置**: 提供默认配置，减少XML配置文件
- **快速启动**: 内嵌Web服务器，可以直接运行
- **生产就绪**: 提供监控、健康检查等生产环境特性
- **约定优于配置**: 遵循约定，减少开发者决策

#### 1.2 Spring Boot vs 传统Spring

| 特性 | 传统Spring | Spring Boot |
|------|------------|-------------|
| 配置方式 | 大量XML配置 | 自动配置 + 注解 |
| 启动方式 | 需要外部容器 | 内嵌容器，直接运行 |
| 依赖管理 | 手动管理版本 | 自动版本管理 |
| 开发效率 | 配置复杂 | 开箱即用 |

### 2. Spring Boot核心特性

#### 2.1 自动配置 (Auto Configuration)

Spring Boot会根据类路径中的依赖自动配置应用程序：

```java
// 主启动类
@SpringBootApplication  // 包含了多个注解的组合
public class PersonalBlogApplication {
    public static void main(String[] args) {
        SpringApplication.run(PersonalBlogApplication.class, args);
    }
}
```

`@SpringBootApplication` 注解包含：
- `@Configuration`: 标识配置类
- `@EnableAutoConfiguration`: 启用自动配置
- `@ComponentScan`: 自动扫描组件

#### 2.2 起步依赖 (Starter Dependencies)

Spring Boot提供了一系列starter依赖，简化依赖管理：

```xml
<!-- Web开发starter -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- 数据访问starter -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

#### 2.3 内嵌服务器

Spring Boot内嵌了Tomcat、Jetty等服务器：

```yaml
# 服务器配置
server:
  port: 8080
  servlet:
    context-path: /api
  tomcat:
    max-threads: 200
```

### 3. 核心注解详解

#### 3.1 组件注解

```java
// 通用组件
@Component
public class MyComponent {
    // 组件逻辑
}

// 控制器组件
@Controller
@RestController  // @Controller + @ResponseBody
public class ArticleController {
    // 控制器逻辑
}

// 服务组件
@Service
public class ArticleService {
    // 业务逻辑
}

// 数据访问组件
@Repository
public class ArticleRepository {
    // 数据访问逻辑
}
```

#### 3.2 依赖注入注解

```java
@Service
public class ArticleService {
    
    // 字段注入 (不推荐)
    @Autowired
    private ArticleRepository articleRepository;
    
    // 构造器注入 (推荐)
    private final ArticleRepository articleRepository;
    
    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    
    // Setter注入
    @Autowired
    public void setArticleRepository(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
}
```

#### 3.3 配置注解

```java
@Configuration
public class AppConfig {
    
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    
    @Bean
    @Primary  // 主要的Bean
    public DataSource primaryDataSource() {
        // 数据源配置
    }
    
    @Bean
    @Qualifier("secondary")  // 限定符
    public DataSource secondaryDataSource() {
        // 备用数据源配置
    }
}
```

### 4. 配置文件详解

#### 4.1 application.yml 结构

```yaml
# 应用配置
spring:
  application:
    name: personal-blog
  
  # 环境配置
  profiles:
    active: dev
  
  # 数据源配置
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password: 
  
  # JPA配置
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        format_sql: true

# 自定义配置
blog:
  title: "我的个人博客"
  description: "分享技术与生活"
  author: "博主"
```

#### 4.2 多环境配置

```yaml
# application.yml (主配置)
spring:
  profiles:
    active: @spring.profiles.active@

---
# application-dev.yml (开发环境)
spring:
  config:
    activate:
      on-profile: dev
  datasource:
    url: jdbc:h2:mem:testdb

---
# application-prod.yml (生产环境)
spring:
  config:
    activate:
      on-profile: prod
  datasource:
    url: jdbc:mysql://localhost:3306/blog
```

#### 4.3 配置属性绑定

```java
@ConfigurationProperties(prefix = "blog")
@Component
public class BlogProperties {
    private String title;
    private String description;
    private String author;
    
    // getter和setter方法
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}
```

### 5. 实战：创建第一个Controller

#### 5.1 创建HelloController

```java
package com.blog.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }
    
    @GetMapping("/hello/{name}")
    public String helloWithName(@PathVariable String name) {
        return "Hello, " + name + "!";
    }
    
    @PostMapping("/hello")
    public String helloPost(@RequestBody String message) {
        return "Received: " + message;
    }
}
```

#### 5.2 测试API

启动应用后，可以通过以下方式测试：

```bash
# GET请求
curl http://localhost:8080/api/hello

# 带参数的GET请求
curl http://localhost:8080/api/hello/张三

# POST请求
curl -X POST http://localhost:8080/api/hello \
     -H "Content-Type: application/json" \
     -d "Hello from client"
```

### 6. 依赖注入深入理解

#### 6.1 控制反转 (IoC)

传统方式：
```java
public class ArticleService {
    private ArticleRepository repository = new ArticleRepository(); // 直接创建依赖
}
```

Spring方式：
```java
@Service
public class ArticleService {
    private final ArticleRepository repository; // 依赖由Spring注入
    
    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }
}
```

#### 6.2 Bean的生命周期

```java
@Component
public class MyBean {
    
    @PostConstruct
    public void init() {
        System.out.println("Bean初始化完成");
    }
    
    @PreDestroy
    public void destroy() {
        System.out.println("Bean即将销毁");
    }
}
```

#### 6.3 Bean的作用域

```java
@Component
@Scope("singleton")  // 单例模式 (默认)
public class SingletonBean { }

@Component
@Scope("prototype")  // 原型模式
public class PrototypeBean { }

@Component
@Scope("request")    // 请求作用域
public class RequestBean { }
```

### 7. 实战练习

#### 7.1 创建配置类

```java
package com.blog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.format.DateTimeFormatter;

@Configuration
public class AppConfig {
    
    @Bean
    public DateTimeFormatter dateTimeFormatter() {
        return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }
}
```

#### 7.2 创建服务类

```java
package com.blog.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TimeService {
    
    private final DateTimeFormatter formatter;
    
    @Autowired
    public TimeService(DateTimeFormatter formatter) {
        this.formatter = formatter;
    }
    
    public String getCurrentTime() {
        return LocalDateTime.now().format(formatter);
    }
}
```

#### 7.3 在Controller中使用

```java
@RestController
@RequestMapping("/api")
public class TimeController {
    
    private final TimeService timeService;
    
    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }
    
    @GetMapping("/time")
    public String getCurrentTime() {
        return timeService.getCurrentTime();
    }
}
```

## 🎯 课后练习

### 练习1: 创建自定义组件
1. 创建一个`@Component`注解的类
2. 在其他类中注入并使用这个组件
3. 观察Spring的依赖注入过程

### 练习2: 配置属性练习
1. 在`application.yml`中添加自定义配置
2. 创建`@ConfigurationProperties`类绑定配置
3. 在Controller中使用这些配置

### 练习3: 多环境配置
1. 创建`application-test.yml`配置文件
2. 配置不同的数据库连接
3. 使用`--spring.profiles.active=test`启动应用

### 练习4: Bean作用域实验
1. 创建不同作用域的Bean
2. 多次注入同一个Bean，观察是否是同一个实例
3. 理解单例和原型模式的区别

## 📚 扩展阅读

- [Spring Boot官方参考文档](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Framework核心概念](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html)
- [依赖注入最佳实践](https://spring.io/blog/2007/07/11/setter-injection-versus-constructor-injection-and-the-use-of-required)

## ❓ 常见问题

**Q: @Autowired、@Resource、@Inject有什么区别？**
A: 
- `@Autowired`: Spring注解，按类型注入
- `@Resource`: Java标准注解，按名称注入
- `@Inject`: Java标准注解，按类型注入

**Q: 什么时候使用@Component，什么时候使用@Service？**
A: 
- `@Component`: 通用组件注解
- `@Service`: 业务逻辑层专用，语义更明确
- `@Repository`: 数据访问层专用
- `@Controller`: 控制层专用

**Q: 循环依赖怎么解决？**
A: 
1. 使用`@Lazy`注解延迟加载
2. 使用Setter注入代替构造器注入
3. 重新设计类结构，避免循环依赖

---

**上一课程**: [课程1: 项目介绍与环境搭建](../课程1-项目介绍与环境搭建/README.md)  
**下一课程**: [课程3: 数据库设计与JPA](../课程3-数据库设计与JPA/README.md)