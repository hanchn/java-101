package com.blog.repository;

import com.blog.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文章数据访问层接口
 * 
 * 继承自JpaRepository，提供基本的CRUD操作和自定义查询方法。
 * Spring Data JPA会自动为接口方法生成实现代码。
 * 
 * 提供的功能：
 * 1. 基础CRUD操作（继承自JpaRepository）
 * 2. 查询已发布的文章（支持分页）
 * 3. 关键词搜索功能
 * 4. 按作者查询文章
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

  /**
   * 查找所有已发布的文章
   * 按创建时间倒序排列（最新的在前）
   * 
   * @return 已发布文章列表，按创建时间降序排序
   */
  List<Article> findByPublishedTrueOrderByCreatedAtDesc();

  /**
   * 分页查询已发布的文章
   * 按创建时间倒序排列，支持分页参数
   * 
   * @param pageable 分页参数，包含页码、每页大小、排序等信息
   * @return 分页结果，包含文章列表和分页信息
   */
  Page<Article> findByPublishedTrueOrderByCreatedAtDesc(Pageable pageable);

  /**
   * 根据关键词搜索文章
   * 在文章标题和内容中进行模糊匹配
   * 使用JPQL自定义查询语句
   * 
   * @param keyword 搜索关键词，会在标题和内容中进行模糊匹配
   * @return 匹配的文章列表
   */
  @Query("SELECT a FROM Article a WHERE a.title LIKE %:keyword% OR a.content LIKE %:keyword%")
  List<Article> findByKeyword(@Param("keyword") String keyword);

  /**
   * 根据作者查询文章
   * 按创建时间倒序排列
   * 
   * @param author 作者姓名，精确匹配
   * @return 该作者的所有文章，按创建时间降序排序
   */
  List<Article> findByAuthorOrderByCreatedAtDesc(String author);
}