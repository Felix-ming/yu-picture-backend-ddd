# Yu Picture Backend (DDD)

图片分享平台后端，采用 DDD（领域驱动设计）分层架构，对图片、用户与空间等核心领域进行建模。

> 学习/练手项目，用于实践 DDD、MyBatis Plus、缓存、分库分表与图片相关能力。

## 技术栈

- Spring Boot 2.7.6
- MyBatis Plus 3.5.9
- MySQL
- Redis + Caffeine
- Sa-Token
- ShardingSphere 5.2.0
- WebSocket + Disruptor
- 腾讯云 COS
- 阿里云 AI / 以图搜图
- Jsoup

## 项目结构

```text
interfaces       # 接口层：Controller、DTO、VO
application      # 应用层：用例编排、业务服务
domain           # 领域层：实体、值对象、领域服务、仓储接口
infrastructure   # 基础设施层：Mapper、缓存、外部 API、持久化实现
shared           # 共享能力：WebSocket、认证、分库分表
```

## 功能概览

- 图片上传、管理与分类
- 用户与空间管理
- 图片搜索与以图搜图
- AI 图片分析扩展
- 基于 Sa-Token 的认证鉴权
- 基于 ShardingSphere 的分库分表
- 基于 WebSocket + Disruptor 的实时消息处理

## 快速开始

1. 初始化数据库：执行 `sql/create_table.sql`。
2. 配置 MySQL、Redis、COS、阿里云 AI 等密钥和地址。
3. 使用 Maven 启动：

```bash
mvn spring-boot:run
```

## 说明

本项目用于学习和展示 DDD 与后端工程实践，不保证生产级可用。
