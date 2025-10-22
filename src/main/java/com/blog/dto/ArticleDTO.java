package com.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 文章数据传输对象（Data Transfer Object）
 * 
 * 用于在客户端和服务端之间传输文章数据，主要用于：
 * 1. 接收客户端提交的文章创建/更新请求
 * 2. 向客户端返回文章数据（不包含敏感信息）
 * 3. 数据验证和格式化
 * 
 * 与Article实体类的区别：
 * - 不包含id、createdAt、updatedAt等系统自动管理的字段
 * - 专门用于API接口的数据传输
 * - 包含数据验证注解，确保输入数据的有效性
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
public class ArticleDTO {

  /**
   * 文章标题
   * 必填字段，长度限制在200个字符以内
   */
  @NotBlank(message = "标题不能为空")
  @Size(max = 200, message = "标题长度不能超过200个字符")
  private String title;

  /**
   * 文章内容
   * 必填字段，支持HTML或Markdown格式
   */
  @NotBlank(message = "内容不能为空")
  private String content;

  /**
   * 文章摘要
   * 可选字段，用于在列表页面显示文章简介
   * 最大长度500个字符
   */
  @Size(max = 500, message = "摘要长度不能超过500个字符")
  private String summary;

  /**
   * 文章作者
   * 记录文章的创建者姓名
   */
  private String author;

  /**
   * 发布状态
   * true: 发布文章，公开可见
   * false: 保存为草稿，默认值
   */
  private Boolean published = false;

  /**
   * 默认构造函数
   * 用于JSON反序列化和框架实例化
   */
  public ArticleDTO() {
  }

  /**
   * 带参数的构造函数
   * 用于快速创建ArticleDTO实例
   * 
   * @param title 文章标题
   * @param content 文章内容
   * @param summary 文章摘要
   * @param author 作者姓名
   * @param published 发布状态
   */
  public ArticleDTO(String title, String content, String summary, String author, Boolean published) {
    this.title = title;
    this.content = content;
    this.summary = summary;
    this.author = author;
    this.published = published;
  }

  // ==================== Getter 和 Setter 方法 ====================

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
   * @return 文章内容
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
   * @return 作者姓名
   */
  public String getAuthor() {
    return author;
  }

  /**
   * 设置文章作者
   * @param author 作者姓名
   */
  public void setAuthor(String author) {
    this.author = author;
  }

  /**
   * 获取发布状态
   * @return true表示已发布，false表示草稿
   */
  public Boolean getPublished() {
    return published;
  }

  /**
   * 设置发布状态
   * @param published 发布状态，true为发布，false为草稿
   */
  public void setPublished(Boolean published) {
    this.published = published;
  }
}