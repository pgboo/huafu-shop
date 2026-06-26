华福超市网上购物系统 - 项目结构
后端技术栈
Spring Boot 3.2.5 + MyBatis-Plus 3.5.6 + MySQL
JWT 认证 + Druid 连接池 + Knife4j API文档
Lombok + EasyExcel + Hutool
数据库 (13张表)
huafu_shop.sql - sys_user, sys_admin, category, product, order_info, order_item, cart, address, collection, comment, banner, news, customer_service

Java 后端 (共约70个类)
层级	内容
Entity	13个实体类 (SysUser, SysAdmin, Category, Product, OrderInfo, OrderItem, Cart, Address, Collection, Comment, Banner, News, CustomerService)
Mapper	13个Mapper接口 + 自定义SQL
Service	12个接口 + 12个实现类
Controller	11个用户端Controller + 7个管理端Controller
Config	WebMvcConfig, MyBatisPlusConfig, SwaggerConfig
Interceptor	UserInterceptor, AdminInterceptor (JWT鉴权)
Common/Util	Result, PageResult, JwtUtil, MD5Util, OrderNoUtil, GlobalExceptionHandler
前端页面 (共27个文件)
用户端 (14页): login, register, index, products, product, cart, orderConfirm, orders, address, collection, userCenter, news, newsDetail, service

管理端 (9页): index(仪表盘), users, categories, products, orders, comments, banners, news, service(客服)

运行方式
执行 huafu_shop.sql 初始化数据库
修改 application.yml 中的数据库连接信息
运行 mvn spring-boot:run
用户端: http://localhost:8080/huafu-shop/index.html
管理端: http://localhost:8080/huafu-shop/login.html (切换到管理员登录)
默认账号: admin / 123456 (管理员), test / 123456 (用户)
