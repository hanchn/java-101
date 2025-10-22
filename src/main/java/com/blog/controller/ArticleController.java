package com.blog.controller;

import com.blog.dto.ArticleDTO;
import com.blog.entity.Article;
import com.blog.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * 文章控制器类
 * 
 * 提供文章相关的RESTful API接口，处理HTTP请求并返回JSON响应。
 * 
 * 主要功能：
 * 1. 文章的CRUD操作（创建、读取、更新、删除）
 * 2. 文章发布状态管理
 * 3. 分页查询支持
 * 4. 文章搜索功能
 * 5. 跨域请求支持
 * 
 * API路径前缀：/api/articles
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "*") // 允许所有域的跨域请求，生产环境建议配置具体域名
public class ArticleController {

  /**
   * 文章业务逻辑服务
   * 通过依赖注入获取ArticleService实例
   */
  @Autowired
  private ArticleService articleService;

  /**
   * 创建新文章
   * 
   * HTTP方法：POST
   * 路径：/api/articles
   * 
   * @param articleDTO 文章数据传输对象，包含文章的基本信息
   *                   使用@Valid注解进行数据验证
   * @return ResponseEntity包装的文章实体，状态码201表示创建成功
   */
  @PostMapping
  public ResponseEntity<Article> createArticle(@Valid @RequestBody ArticleDTO articleDTO) {
    try {
      Article article = articleService.createArticle(articleDTO);
      return new ResponseEntity<>(article, HttpStatus.CREATED);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 获取所有文章
   * 
   * HTTP方法：GET
   * 路径：/api/articles
   * 
   * 返回所有文章，包括已发布和草稿状态（管理员功能）
   * 
   * @return ResponseEntity包装的文章列表，状态码200表示成功
   */
  @GetMapping
  public ResponseEntity<List<Article>> getAllArticles() {
    try {
      List<Article> articles = articleService.getAllArticles();
      return new ResponseEntity<>(articles, HttpStatus.OK);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 获取已发布的文章列表
   * 
   * HTTP方法：GET
   * 路径：/api/articles/published
   * 
   * 只返回已发布状态的文章，按创建时间倒序排列
   * 适用于前台博客展示
   * 
   * @return ResponseEntity包装的已发布文章列表
   */
  @GetMapping("/published")
  public ResponseEntity<List<Article>> getPublishedArticles() {
    try {
      List<Article> articles = articleService.getPublishedArticles();
      return new ResponseEntity<>(articles, HttpStatus.OK);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 分页获取已发布的文章
   * 
   * HTTP方法：GET
   * 路径：/api/articles/published/page
   * 
   * 支持分页参数，适用于文章列表页面
   * 
   * @param page 页码，从0开始，默认值为0
   * @param size 每页大小，默认值为10
   * @return ResponseEntity包装的分页结果，包含文章列表和分页信息
   */
  @GetMapping("/published/page")
  public ResponseEntity<Page<Article>> getPublishedArticlesPage(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size) {
    try {
      Pageable pageable = PageRequest.of(page, size);
      Page<Article> articles = articleService.getPublishedArticles(pageable);
      return new ResponseEntity<>(articles, HttpStatus.OK);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 根据ID获取单篇文章
   * 
   * HTTP方法：GET
   * 路径：/api/articles/{id}
   * 
   * @param id 文章的唯一标识符，通过路径参数传递
   * @return ResponseEntity包装的文章实体，如果文章不存在返回404状态码
   */
  @GetMapping("/{id}")
  public ResponseEntity<Article> getArticleById(@PathVariable Long id) {
    try {
      Optional<Article> article = articleService.getArticleById(id);
      if (article.isPresent()) {
        return new ResponseEntity<>(article.get(), HttpStatus.OK);
      } else {
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
      }
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 更新现有文章
   * 
   * HTTP方法：PUT
   * 路径：/api/articles/{id}
   * 
   * @param id 要更新的文章ID，通过路径参数传递
   * @param articleDTO 包含更新数据的DTO对象，使用@Valid进行验证
   * @return ResponseEntity包装的更新后文章实体，如果文章不存在返回404状态码
   */
  @PutMapping("/{id}")
  public ResponseEntity<Article> updateArticle(@PathVariable Long id, @Valid @RequestBody ArticleDTO articleDTO) {
    try {
      Article updatedArticle = articleService.updateArticle(id, articleDTO);
      return new ResponseEntity<>(updatedArticle, HttpStatus.OK);
    } catch (RuntimeException e) {
      return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 删除文章
   * 
   * HTTP方法：DELETE
   * 路径：/api/articles/{id}
   * 
   * @param id 要删除的文章ID，通过路径参数传递
   * @return ResponseEntity包装的操作结果消息
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteArticle(@PathVariable Long id) {
    try {
      articleService.deleteArticle(id);
      return new ResponseEntity<>("文章删除成功", HttpStatus.OK);
    } catch (RuntimeException e) {
      return new ResponseEntity<>("文章不存在", HttpStatus.NOT_FOUND);
    } catch (Exception e) {
      return new ResponseEntity<>("删除失败", HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 发布文章
   * 
   * HTTP方法：PUT
   * 路径：/api/articles/{id}/publish
   * 
   * 将指定文章的状态从草稿改为已发布
   * 
   * @param id 要发布的文章ID，通过路径参数传递
   * @return ResponseEntity包装的更新后文章实体
   */
  @PutMapping("/{id}/publish")
  public ResponseEntity<Article> publishArticle(@PathVariable Long id) {
    try {
      Article publishedArticle = articleService.publishArticle(id);
      return new ResponseEntity<>(publishedArticle, HttpStatus.OK);
    } catch (RuntimeException e) {
      return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * 搜索文章
   * 
   * HTTP方法：GET
   * 路径：/api/articles/search
   * 
   * 根据关键词在文章标题和内容中进行模糊搜索
   * 
   * @param keyword 搜索关键词，通过查询参数传递
   * @return ResponseEntity包装的匹配文章列表
   */
  @GetMapping("/search")
  public ResponseEntity<List<Article>> searchArticles(@RequestParam String keyword) {
    try {
      List<Article> articles = articleService.searchArticles(keyword);
      return new ResponseEntity<>(articles, HttpStatus.OK);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }
}