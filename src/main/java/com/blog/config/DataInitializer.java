package com.blog.config;

import com.blog.entity.Article;
import com.blog.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 数据初始化器
 * 
 * 实现CommandLineRunner接口，在Spring Boot应用启动完成后自动执行。
 * 主要用于初始化测试数据，确保系统有基础数据可供演示和测试。
 * 
 * 功能：
 * 1. 检查数据库中是否已有文章数据
 * 2. 如果数据库为空，则自动创建一些示例文章
 * 3. 包含已发布和草稿状态的文章，用于测试不同场景
 * 
 * 注意：此类仅用于开发和演示环境，生产环境应该移除或禁用
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@Component
public class DataInitializer implements CommandLineRunner {

  /**
   * 文章数据访问层
   * 用于检查和创建初始化数据
   */
  @Autowired
  private ArticleRepository articleRepository;

  /**
   * 应用启动后执行的初始化方法
   * 
   * 在Spring Boot应用完全启动后自动调用此方法。
   * 检查数据库中是否已有文章数据，如果没有则创建示例数据。
   * 
   * @param args 命令行参数（通常不使用）
   * @throws Exception 如果初始化过程中发生错误
   */
  @Override
  public void run(String... args) throws Exception {
    // 检查数据库中是否已有文章数据，避免重复初始化
    if (articleRepository.count() == 0) {
      
      // 创建第一篇文章 - 欢迎文章（已发布）
      Article article1 = new Article(
          "欢迎来到我的博客",
          "这是我的第一篇博客文章，欢迎大家关注！在这里我会分享技术心得、生活感悟等内容。",
          "博客开张第一篇文章",
          "博主");
      article1.setPublished(true); // 设置为已发布状态

      // 创建第二篇文章 - 技术教程（已发布）
      Article article2 = new Article(
          "Spring Boot 入门指南",
          "Spring Boot 是一个基于 Spring 框架的快速开发框架，它简化了 Spring 应用的配置和部署。本文将介绍如何快速上手 Spring Boot 开发。",
          "Spring Boot 快速入门教程",
          "博主");
      article2.setPublished(true); // 设置为已发布状态

      // 创建第三篇文章 - 草稿文章（未发布）
      Article article3 = new Article(
          "草稿文章",
          "这是一篇草稿文章，还没有发布。",
          "未发布的草稿",
          "博主");
      article3.setPublished(false); // 设置为草稿状态

      // 保存所有示例文章到数据库
      articleRepository.save(article1);
      articleRepository.save(article2);
      articleRepository.save(article3);
      
      System.out.println("数据初始化完成：已创建3篇示例文章（2篇已发布，1篇草稿）");
    } else {
      System.out.println("数据库中已存在文章数据，跳过初始化");
    }
  }
}