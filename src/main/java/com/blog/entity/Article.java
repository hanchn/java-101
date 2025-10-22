package com.blog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 文章实体类
 * 
 * 这是博客系统的核心实体，代表一篇博客文章。
 * 使用JPA注解映射到数据库表"articles"。
 * 
 * 包含的字段：
 * - id: 文章唯一标识符（主键，自增）
 * - title: 文章标题（必填，最大200字符）
 * - content: 文章内容（必填，TEXT类型）
 * - summary: 文章摘要（可选，最大500字符）
 * - author: 作者名称
 * - createdAt: 创建时间（自动设置）
 * - updatedAt: 更新时间（自动更新）
 * - published: 发布状态（默认false，表示草稿状态）
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "articles")
public class Article {

  /**
   * 文章ID - 主键
   * 使用数据库自增策略生成唯一标识符
   */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  /**
   * 文章标题
   * 必填字段，长度限制在200个字符以内
   * 在数据库中设置为非空约束
   */
  @NotBlank(message = "标题不能为空")
  @Size(max = 200, message = "标题长度不能超过200个字符")
  @Column(nullable = false, length = 200)
  private String title;

  /**
   * 文章内容
   * 必填字段，使用TEXT类型存储大量文本内容
   * 支持HTML格式或Markdown格式
   */
  @NotBlank(message = "内容不能为空")
  @Column(nullable = false, columnDefinition = "TEXT")
  private String content;

  /**
   * 文章摘要
   * 可选字段，用于在文章列表中显示简短描述
   * 最大长度500个字符
   */
  @Size(max = 500, message = "摘要长度不能超过500个字符")
  @Column(length = 500)
  private String summary;

  /**
   * 文章作者
   * 记录文章的创建者或作者姓名
   */
  @Column(name = "author")
  private String author;

  /**
   * 创建时间
   * 文章首次创建的时间戳
   * 通过@PrePersist自动设置
   */
  @Column(name = "created_at")
  private LocalDateTime createdAt;

  /**
   * 更新时间
   * 文章最后一次修改的时间戳
   * 通过@PreUpdate自动更新
   */
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  /**
   * 发布状态
   * true: 已发布，公开可见
   * false: 草稿状态，仅作者可见
   * 默认值为false
   */
  @Column(name = "published")
  private Boolean published = false;

  /**
   * 默认构造函数
   * JPA要求实体类必须有无参构造函数
   */
  public Article() {
  }

  /**
   * 带参数的构造函数
   * 用于创建新文章实例，自动设置创建时间和更新时间
   * 
   * @param title 文章标题
   * @param content 文章内容
   * @param summary 文章摘要
   * @param author 作者名称
   */
  public Article(String title, String content, String summary, String author) {
    this.title = title;
    this.content = content;
    this.summary = summary;
    this.author = author;
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  /**
   * JPA生命周期回调 - 持久化前执行
   * 在实体被保存到数据库之前自动设置创建时间和更新时间
   */
  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
  }

  /**
   * JPA生命周期回调 - 更新前执行
   * 在实体被更新到数据库之前自动更新修改时间
   */
  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  // ==================== Getter 和 Setter 方法 ====================

  /**
   * 获取文章ID
   * @return 文章的唯一标识符
   */
  public Long getId() {
    return id;
  }

  /**
   * 设置文章ID
   * @param id 文章的唯一标识符
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * 获取文章标题
   * @return 文章标题
   */
  public String getTitle() {
    return title;
  }

  /**
   * 设置文章标题
   * @param title 文章标题，不能为空且长度不超过200字符
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * 获取文章内容
   * @return 文章的完整内容
   */
  public String getContent() {
    return content;
  }

  /**
   * 设置文章内容
   * @param content 文章内容，不能为空
   */
  public void setContent(String content) {
    this.content = content;
  }

  /**
   * 获取文章摘要
   * @return 文章摘要，可能为null
   */
  public String getSummary() {
    return summary;
  }

  /**
   * 设置文章摘要
   * @param summary 文章摘要，长度不超过500字符
   */
  public void setSummary(String summary) {
    this.summary = summary;
  }

  /**
   * 获取文章作者
   * @return 文章作者姓名
   */
  public String getAuthor() {
    return author;
  }

  /**
   * 设置文章作者
   * @param author 文章作者姓名
   */
  public void setAuthor(String author) {
    this.author = author;
  }

  /**
   * 获取文章创建时间
   * @return 文章首次创建的时间戳
   */
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * 设置文章创建时间
   * @param createdAt 文章创建时间
   */
  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  /**
   * 获取文章更新时间
   * @return 文章最后修改的时间戳
   */
  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  /**
   * 设置文章更新时间
   * @param updatedAt 文章更新时间
   */
  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  /**
   * 获取文章发布状态
   * @return true表示已发布，false表示草稿状态
   */
  public Boolean getPublished() {
    return published;
  }

  /**
   * 设置文章发布状态
   * @param published 发布状态，true为已发布，false为草稿
   */
  public void setPublished(Boolean published) {
    this.published = published;
  }
}