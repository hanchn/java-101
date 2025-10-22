package com.blog.service;

import com.blog.dto.ArticleDTO;
import com.blog.entity.Article;
import com.blog.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 文章业务逻辑服务类
 * 
 * 负责处理文章相关的业务逻辑，包括：
 * 1. 文章的创建、查询、更新、删除操作
 * 2. 文章发布状态管理
 * 3. 文章搜索功能
 * 4. 数据传输对象(DTO)与实体对象的转换
 * 
 * 使用@Transactional注解确保数据操作的事务性，
 * 查询操作使用readOnly=true优化性能。
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@Service
@Transactional
public class ArticleService {

  /**
   * 文章数据访问层
   * 通过依赖注入获取ArticleRepository实例
   */
  @Autowired
  private ArticleRepository articleRepository;

  /**
   * 创建新文章
   * 将ArticleDTO转换为Article实体并保存到数据库
   * 
   * @param articleDTO 文章数据传输对象，包含文章的基本信息
   * @return 保存后的文章实体，包含自动生成的ID和时间戳
   * @throws IllegalArgumentException 当输入数据验证失败时抛出
   */
  public Article createArticle(ArticleDTO articleDTO) {
    Article article = new Article();
    article.setTitle(articleDTO.getTitle());
    article.setContent(articleDTO.getContent());
    article.setSummary(articleDTO.getSummary());
    article.setAuthor(articleDTO.getAuthor());
    article.setPublished(articleDTO.getPublished());

    return articleRepository.save(article);
  }

  /**
   * 获取所有文章
   * 包括已发布和草稿状态的文章（管理员功能）
   * 
   * @return 所有文章的列表
   */
  @Transactional(readOnly = true)
  public List<Article> getAllArticles() {
    return articleRepository.findAll();
  }

  /**
   * 获取所有已发布的文章
   * 按创建时间倒序排列，用于前台展示
   * 
   * @return 已发布文章列表，按创建时间降序排序
   */
  @Transactional(readOnly = true)
  public List<Article> getPublishedArticles() {
    return articleRepository.findByPublishedTrueOrderByCreatedAtDesc();
  }

  /**
   * 分页获取已发布的文章
   * 支持分页参数，适用于文章列表页面
   * 
   * @param pageable 分页参数，包含页码、每页大小、排序信息
   * @return 分页结果，包含文章列表和分页元数据
   */
  @Transactional(readOnly = true)
  public Page<Article> getPublishedArticles(Pageable pageable) {
    return articleRepository.findByPublishedTrueOrderByCreatedAtDesc(pageable);
  }

  /**
   * 根据ID获取单篇文章
   * 支持获取任何状态的文章（已发布或草稿）
   * 
   * @param id 文章的唯一标识符
   * @return Optional包装的文章对象，如果文章不存在则为空
   */
  @Transactional(readOnly = true)
  public Optional<Article> getArticleById(Long id) {
    return articleRepository.findById(id);
  }

  /**
   * 更新现有文章
   * 根据文章ID更新文章的所有可编辑字段
   * 
   * @param id 要更新的文章ID
   * @param articleDTO 包含更新数据的DTO对象
   * @return 更新后的文章实体
   * @throws RuntimeException 当指定ID的文章不存在时抛出
   */
  public Article updateArticle(Long id, ArticleDTO articleDTO) {
    Optional<Article> optionalArticle = articleRepository.findById(id);
    if (optionalArticle.isPresent()) {
      Article article = optionalArticle.get();
      article.setTitle(articleDTO.getTitle());
      article.setContent(articleDTO.getContent());
      article.setSummary(articleDTO.getSummary());
      article.setAuthor(articleDTO.getAuthor());
      article.setPublished(articleDTO.getPublished());

      return articleRepository.save(article);
    }
    throw new RuntimeException("文章不存在，ID: " + id);
  }

  /**
   * 删除文章
   * 根据文章ID从数据库中永久删除文章
   * 
   * @param id 要删除的文章ID
   * @throws RuntimeException 当指定ID的文章不存在时抛出
   */
  public void deleteArticle(Long id) {
    if (articleRepository.existsById(id)) {
      articleRepository.deleteById(id);
    } else {
      throw new RuntimeException("文章不存在，ID: " + id);
    }
  }

  /**
   * 发布文章
   * 将指定文章的状态从草稿改为已发布
   * 
   * @param id 要发布的文章ID
   * @return 更新后的文章实体
   * @throws RuntimeException 当指定ID的文章不存在时抛出
   */
  public Article publishArticle(Long id) {
    Optional<Article> optionalArticle = articleRepository.findById(id);
    if (optionalArticle.isPresent()) {
      Article article = optionalArticle.get();
      article.setPublished(true);
      return articleRepository.save(article);
    }
    throw new RuntimeException("文章不存在，ID: " + id);
  }

  /**
   * 搜索文章
   * 根据关键词在文章标题和内容中进行模糊搜索
   * 
   * @param keyword 搜索关键词
   * @return 匹配的文章列表，包括已发布和草稿状态的文章
   */
  @Transactional(readOnly = true)
  public List<Article> searchArticles(String keyword) {
    return articleRepository.findByKeyword(keyword);
  }
}