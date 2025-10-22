package com.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 个人博客系统主应用程序类
 * 
 * 这是Spring Boot应用程序的入口点，负责启动整个博客系统。
 * 使用@SpringBootApplication注解来启用自动配置、组件扫描和配置类功能。
 * 
 * 功能特性：
 * - 支持多环境配置（开发、测试、生产、预发布）
 * - 集成H2内存数据库（开发/测试）和MySQL数据库（生产/预发布）
 * - 提供RESTful API接口
 * - 支持文章的CRUD操作
 * - 包含全局异常处理
 * - 支持跨域请求（CORS）
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@SpringBootApplication
public class PersonalBlogApplication {

  /**
   * 应用程序主入口方法
   * 
   * 启动Spring Boot应用程序，初始化Spring容器，
   * 加载配置文件，启动内嵌的Web服务器。
   * 
   * @param args 命令行参数，可用于传递配置参数
   *             例如：--spring.profiles.active=prod 来指定运行环境
   */
  public static void main(String[] args) {
    SpringApplication.run(PersonalBlogApplication.class, args);
  }
}