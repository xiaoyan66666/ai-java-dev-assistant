# ai-java-dev-assistant

一个最小可运行的 Spring Boot 单体 CRUD 示例项目。

## 技术栈

- Java 8
- Spring Boot 2.7.18
- Maven
- Spring Web
- Bean Validation
- JUnit 5 / MockMvc

## 目录结构

```text
src
├── main
│   ├── java/com/example/assistant
│   │   ├── controller
│   │   ├── dto
│   │   ├── exception
│   │   ├── model
│   │   ├── repository
│   │   └── service
│   └── resources
└── test
    └── java/com/example/assistant
```

## 启动

```bash
mvn spring-boot:run
```

服务默认端口：`8080`

## 接口

### 创建用户

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","email":"alice@example.com"}'
```

### 查询用户列表

```bash
curl http://localhost:8080/api/users
```

### 查询单个用户

```bash
curl http://localhost:8080/api/users/1
```

### 更新用户

```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Bob","email":"bob@example.com"}'
```

### 删除用户

```bash
curl -X DELETE http://localhost:8080/api/users/1
```

## 测试

```bash
mvn test
```
