
## 数据库设计

### 主要数据表
- `tb_user`: 用户信息表
- `tb_order`: 订单/商品表
- `tb_finance`: 融资信息表
- `tb_expert`: 专家信息表
- `tb_knowledge`: 知识库表
- `tb_question`: 问答表
- `tb_bank`: 银行信息表
- `tb_purchase`: 购买记录表
- `tb_shoppingcart`: 购物车表

## 快速开始

### 环境要求
- JDK 8+
- MySQL 8.0+
- Redis 6.0+
- Maven 3.6+

### 安装步骤

1. **克隆项目**
   ```bash
   git clone [项目地址]
   cd RongXiaoTong/RongXiaoTong
   ```

2. **配置数据库**
   - 创建数据库 `rongxiaotong`
   - 修改 `application.yml` 中的数据库连接信息

3. **配置Redis**
   - 确保Redis服务运行在localhost:6379
   - 或修改配置文件中的Redis连接信息

4. **配置文件上传路径**
   - 修改 `application.yml` 中的文件上传路径配置

5. **运行项目**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

6. **访问接口文档**
   - 启动后访问: http://localhost:9090/swagger-ui.html

## API接口

### 用户模块
- `POST /user/add` - 用户注册
- `GET /user/loginSelectByUsername` - 获取用户信息
- `PUT /user/loginUpdateByUsername` - 更新用户信息
- `POST /user/loginUpdatePassword` - 修改密码

### 订单模块
- `GET /order/All/{pageNum}` - 分页查询所有商品
- `POST /order` - 发布商品
- `GET /order/selectById/{id}` - 查询商品详情
- `PUT /order/{id}` - 修改商品信息

### 金融服务模块
- `POST /finance/add` - 申请单人贷款
- `POST /finance/addFinanceMulti` - 申请组合贷款
- `GET /finance/selectByName` - 查询融资情况
- `GET /finance/selectbank` - 查询银行信息

### 知识模块
- `GET /knowledge/{pageNum}` - 分页查询知识
- `POST /knowledge` - 发布知识（专家权限）
- `GET /knowledge/selectByUsername` - 查询我的知识

### 问答模块
- `POST /question/add` - 提交问题
- `GET /question/findAllQues/{pageNum}` - 分页查询问答
- `GET /question/findExpert/{pageNum}` - 查询专家列表

## 安全特性

- JWT Token认证
- 密码BCrypt加密
- 角色权限控制
- 跨域请求支持
- 全局异常处理

## 配置说明

### 数据库配置
```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/rongxiaotong?serverTimezone=GMT%2B8&useUnicode=true&characterEncodeing=UTF-8&useSSL=false
    username: root
    password: 123456
```

### Redis配置
```yaml
spring:
  redis:
    host: localhost
    port: 6379
```

### 文件上传配置
```yaml
spring:
  servlet:
    multipart:
      enabled: true
      max-file-size: 500MB
      max-request-size: 500MB
```

## 开发规范

- 使用Lombok减少样板代码
- 统一使用Result封装返回结果
- 使用Hibernate Validator进行参数校验
- 使用Swagger生成API文档
- 遵循RESTful API设计规范

## 部署说明

1. 打包项目: `mvn clean package`
2. 运行jar包: `java -jar target/RongXiaoTong-1.0-SNAPSHOT.jar`
3. 配置Nginx进行静态资源访问
4. 配置SSL证书（生产环境）

## 贡献指南

1. Fork项目
2. 创建功能分支
3. 提交更改
4. 推送到分支
5. 创建Pull Request

## 许可证

本项目采用MIT许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 联系方式

如有问题或建议，请联系开发团队。

---

**注意**: 这是一个农业金融服务平台的后端项目，集成了用户管理、订单管理、金融服务、专家咨询等核心功能。请确保在生产环境中正确配置数据库、Redis和文件存储路径。
