# 个人博客后端服务

这是一个基于 Spring Boot 的个人博客后端服务，提供文章管理的 RESTful API。

## 功能特性

- 文章的增删改查
- 文章发布/草稿状态管理
- 文章搜索功能
- 分页查询支持
- 数据验证
- 全局异常处理
- 跨域支持
- 多环境配置支持

## 技术栈

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 数据库（开发/测试环境）
- MySQL 数据库（生产/预发布环境）
- Maven

## 快速开始

### 环境要求

- JDK 17 或更高版本
- Maven 3.6 或更高版本

### 运行项目

1. 克隆项目到本地
2. 在项目根目录执行：

#### 方式一：使用Maven命令启动

```bash
# 开发环境（默认）
mvn spring-boot:run

# 或者指定开发环境
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# 测试环境
mvn spring-boot:run -Dspring-boot.run.profiles=test

# 生产环境
mvn spring-boot:run -Dspring-boot.run.profiles=prod

# 预发布环境
mvn spring-boot:run -Dspring-boot.run.profiles=staging
```

#### 方式二：使用JAR包启动

```bash
# 先打包项目
mvn clean package

# 启动不同环境
java -jar -Dspring.profiles.active=dev target/personal-blog-0.0.1-SNAPSHOT.jar
java -jar -Dspring.profiles.active=test target/personal-blog-0.0.1-SNAPSHOT.jar
java -jar -Dspring.profiles.active=prod target/personal-blog-0.0.1-SNAPSHOT.jar
java -jar -Dspring.profiles.active=staging target/personal-blog-0.0.1-SNAPSHOT.jar
```

#### 方式三：使用启动脚本

```bash
# 给脚本执行权限
chmod +x scripts/*.sh

# 启动不同环境
./scripts/start-dev.sh      # 开发环境
./scripts/start-test.sh     # 测试环境
./scripts/start-prod.sh     # 生产环境
./scripts/start-staging.sh  # 预发布环境
```

#### 方式四：通过环境变量启动

```bash
# 设置环境变量
export SPRING_PROFILES_ACTIVE=prod

# 启动应用
java -jar target/personal-blog-0.0.1-SNAPSHOT.jar
```

3. 服务启动后，访问对应环境的地址：
   - 开发环境：http://localhost:8080
   - 测试环境：http://localhost:8081
   - 生产环境：http://localhost:8080
   - 预发布环境：http://localhost:8080

## 环境配置

项目支持多环境配置，包括开发、测试、生产和预发布环境。

### 环境说明

| 环境 | Profile | 端口 | 数据库 | 说明 |
|------|---------|------|--------|------|
| 开发环境 | dev | 8080 | H2内存数据库 | 默认环境，显示详细日志和SQL |
| 测试环境 | test | 8081 | H2内存数据库 | 用于自动化测试 |
| 生产环境 | prod | 8080 | MySQL | 生产环境，优化性能配置 |
| 预发布环境 | staging | 8080 | MySQL | 预发布测试环境 |

### 环境变量配置

复制 `.env.example` 为 `.env` 并修改相应的配置：

```bash
cp .env.example .env
```

主要环境变量：
- `DB_USERNAME`: 数据库用户名
- `DB_PASSWORD`: 数据库密码
- `SPRING_PROFILES_ACTIVE`: 激活的环境配置

### 数据库控制台

项目使用 H2 内存数据库，可以通过以下地址访问数据库控制台：

- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:blogdb
- 用户名: sa
- 密码: password

## API 接口

### 文章管理

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/articles | 创建文章 |
| GET | /api/articles | 获取所有文章 |
| GET | /api/articles/published | 获取已发布文章 |
| GET | /api/articles/published/page | 分页获取已发布文章 |
| GET | /api/articles/{id} | 根据ID获取文章 |
| PUT | /api/articles/{id} | 更新文章 |
| DELETE | /api/articles/{id} | 删除文章 |
| PUT | /api/articles/{id}/publish | 发布文章 |
| GET | /api/articles/search?keyword={keyword} | 搜索文章 |

### 请求示例

#### 创建文章

```bash
curl -X POST http://localhost:8080/api/articles \
  -H "Content-Type: application/json" \
  -d '{
    "title": "我的新文章",
    "content": "这是文章内容...",
    "summary": "文章摘要",
    "author": "作者名",
    "published": true
  }'
```

#### 获取已发布文章

```bash
curl http://localhost:8080/api/articles/published
```

#### 分页获取文章

```bash
curl "http://localhost:8080/api/articles/published/page?page=0&size=5"
```

## 项目结构

src/main/java/com/blog/
├── PersonalBlogApplication.java    # 主启动类
├── config/
│   └── DataInitializer.java       # 数据初始化
├── controller/
│   └── ArticleController.java     # 文章控制器
├── dto/
│   └── ArticleDTO.java           # 数据传输对象
├── entity/
│   └── Article.java              # 文章实体
├── exception/
│   └── GlobalExceptionHandler.java # 全局异常处理
├── repository/
│   └── ArticleRepository.java     # 数据访问层
└── service/
└── ArticleService.java        # 业务逻辑层


## 开发说明

- 项目使用了 Spring Boot 的自动配置特性
- 开发和测试环境使用 H2 内存数据库，重启后数据会丢失
- 生产和预发布环境使用 MySQL 数据库进行数据持久化
- 项目包含了基本的数据验证和异常处理
- 支持跨域请求，便于前端调用
- 支持多环境配置，可根据需要切换不同的运行环境

### 生产环境部署注意事项

1. **数据库准备**：确保MySQL数据库已安装并创建相应的数据库
2. **环境变量**：正确配置数据库连接信息
3. **日志目录**：确保日志目录有写入权限
4. **端口配置**：确保配置的端口未被占用
5. **JVM参数**：生产环境建议配置合适的JVM参数

```bash
# 生产环境启动示例（带JVM参数）
java -Xms512m -Xmx1024m -XX:+UseG1GC \
     -Dspring.profiles.active=prod \
     -jar target/personal-blog-0.0.1-SNAPSHOT.jar
```

## 扩展功能

可以考虑添加以下功能：

- 用户认证和授权
- 文章分类和标签
- 评论系统
- 文件上传（图片等）
- 缓存支持
- 日志记录
- API 文档（Swagger）