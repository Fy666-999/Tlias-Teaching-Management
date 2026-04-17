# Tlias Web Management

智学习管理系统后端 | Spring Boot 3 + MyBatis + JWT

## 🚀 技术栈

- **核心框架**: Spring Boot 3.5.13 + Java 17
- **数据持久**: MyBatis 3.0.5 + MySQL 8.0 + PageHelper 分页
- **安全认证**: JWT (jjwt) + Filter 拦截 + ThreadLocal 上下文管理
- **AOP 切面**: Spring AOP 实现操作日志和登录日志自动记录
- **文件存储**: 阿里云 OSS 对象存储
- **工具库**: Lombok + Logback

## ✨ 功能亮点

### 🔐 JWT 认证体系

- TokenFilter 统一拦截验证
- ThreadLocal 存储用户上下文（CurrentHolder + JwtContext）
- 登录成功后自动生成并返回 JWT

### 📝 AOP 日志系统

- **操作日志**: 自定义 `@Log` 注解，无侵入式记录方法执行信息
- **登录日志**: 自动拦截登录接口，记录用户名、登录时间、耗时、JWT
- 使用 `joinPoint.getArgs()` 获取方法参数，`proceed()` 执行原方法

### 👥 员工管理

- 分页查询 + 条件筛选（姓名、性别、入职时间范围）
- 逻辑外键约束：班主任不可删除
- 事务控制：员工信息与工作经历同步保存/更新

### 🎓 班级学生管理

- 联表查询：班级列表自动关联学生数量
- MyBatis XML 动态 SQL：支持多条件组合查询
- 批量删除学生

### 📊 数据统计

- SQL CASE WHEN 实现分类统计（员工职位分布）
- 子查询优化复杂统计场景

### ☁️ 文件上传

- 集成阿里云 OSS SDK
- 自动生成唯一文件名，返回访问 URL

## 📦 项目结构

src/main/java/com/example/
├── controller/      # RESTful API 控制器
├── service/         # 业务逻辑层（接口 + 实现）
├── mapper/          # MyBatis Mapper（接口 + XML）
├── pojo/            # 实体类 + VO + DTO
├── filter/          # TokenFilter（JWT 验证）
├── aop/             # OperationLogAspect + LoginLogAspect
├── util/            # JwtUtils, CurrentHolder, JwtContext, AliyunOSSOperator
├── anno/            # @Log 自定义注解
└── exception/       # GlobalExceptionHandler
## 🛠️ 快速启动

### 1. 环境准备

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

### 2. 配置数据库

sql CREATE DATABASE tlias DEFAULT CHARACTER SET utf8mb4;

### 3. 修改配置

编辑 `application.yml`：
yaml spring:
       datasource: 
         url: jdbc:mysql://localhost:3306/tlias 
         username: root 
         password: your_password
      aliyun: 
        oss: 
         endpoint: https://oss-cn-guangzhou.aliyuncs.com bucketName: your-bucket

### 4. 运行

bash mvn spring-boot:run
访问: `http://localhost:8080`

## 📡 核心 API

| 模块 | 接口                 | 说明                 |
| ---- | -------------------- | -------------------- |
| 认证 | `POST /login`        | 登录获取 JWT         |
| 员工 | `GET /emps`          | 分页查询             |
| 员工 | `POST /emps`         | 新增（含工作经历）   |
| 员工 | `DELETE /emps/{ids}` | 批量删除             |
| 部门 | `GET /depts`         | 列表查询             |
| 班级 | `GET /classes`       | 分页查询（含学生数） |
| 学生 | `GET /students`      | 分页查询             |
| 日志 | `GET /log/page`      | 操作日志分页         |
| 上传 | `POST /upload`       | 图片上传到 OSS       |

## 💡 核心技术实现

### ThreadLocal 上下文管理

java // 登录时存储 JWT JwtContext.setJwt(jwt);
// AOP 中直接获取 String jwt = JwtContext.getJwt();
// 请求结束清理 JwtContext.remove();

### AOP 环绕通知记录日志

```java
java 
@Around("@annotation(com.example.anno.Log)") 
public Object around(ProceedingJoinPoint joinPoint) throws Throwable
{ long start = System.currentTimeMillis();
  Object result = joinPoint.proceed(); // 执行原方法 
  long cost = System.currentTimeMillis() - start;// 记录日志：类名、方法名、参数、返回值、耗时
  log.info("操作日志...");
  return result;
}
```



### MyBatis 动态 SQL

xml 

<select id="list" resultType="Emp">
    SELECT * FROM emp
    <where>
        <if test="name != null and name != ''">
            AND name LIKE CONCAT('%', #{name}, '%')
        </if>
        <if test="gender != null">
            AND gender = #{gender}
        </if>
    </where>
    ORDER BY create_time DESC
</select>




### 逻辑外键约束

```java
@Transactional 
public Result deleteByIds(Integer[] ids) {
  for (Integer id : ids) {
   long count = empMapper.countHeadTeacherById(id); 
   if (count > 0) { return Result.error("班主任不可删除"); } 
  }
  empMapper.delete(ids); return Result.success(); 
}
```



## 📌 注意事项

- JWT 密钥配置在 `JwtUtils.SECRET_KEY`
- 文件大小限制：单文件 10MB，总请求 100MB
- 删除员工前会校验是否为班主任
- 操作日志通过 `@Log` 注解标记需要记录的方法

## 📄 License

MIT
