# RBAC 权限管理系统 (Java 版)

基于 Spring Boot + MyBatis-Plus + JWT 的 RBAC 权限管理系统。

## 技术栈

- **后端框架**: Spring Boot 3.x
- **ORM 框架**: MyBatis-Plus
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **安全**: Spring Security + JWT
- **文档**: SpringDoc OpenAPI

## 功能特性

- ✅ RBAC 基础权限管理（用户-角色-权限）
- ✅ 数据权限（行级、字段级）
- ✅ JWT 认证与授权
- ✅ Redis 缓存支持
- ✅ RESTful API
- ✅ Swagger 文档

## 快速开始

```bash
# 克隆项目
git clone https://github.com/xiaojunjie222/rbac-permission-system-java.git

# 进入项目
cd rbac-permission-system-java

# 启动服务
docker-compose up -d

# 运行应用
./mvnw spring-boot:run
```

## 项目结构

```
src/main/java/com/rbac/
├── config/          # 配置类
├── controller/      # 控制器
├── service/         # 服务层
├── mapper/          # 数据访问层
├── entity/          # 实体类
├── dto/             # 数据传输对象
├── vo/              # 视图对象
├── common/          # 公共类
└── RbacApplication.java
```

## API 文档

启动后访问: http://localhost:8080/swagger-ui.html

## 许可证

MIT