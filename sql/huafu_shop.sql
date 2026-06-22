-- ============================================
-- 华福超市网上购物系统 数据库初始化脚本
-- ============================================

CREATE DATABASE IF NOT EXISTS huafu_shop DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE huafu_shop;

-- ----------------------------
-- 1. 用户表
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0禁用 1正常',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ----------------------------
-- 2. 管理员表
-- ----------------------------
DROP TABLE IF EXISTS `sys_admin`;
CREATE TABLE `sys_admin` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0禁用 1正常',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- ----------------------------
-- 3. 商品分类表
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name` VARCHAR(100) NOT NULL COMMENT '分类名称',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0禁用 1正常',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类表';

-- ----------------------------
-- 4. 商品信息表
-- ----------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '商品ID',
    `name` VARCHAR(200) NOT NULL COMMENT '商品名称',
    `category_id` BIGINT DEFAULT NULL COMMENT '分类ID',
    `price` DECIMAL(10,2) NOT NULL COMMENT '商品价格',
    `original_price` DECIMAL(10,2) DEFAULT NULL COMMENT '原价',
    `stock` INT DEFAULT 0 COMMENT '库存',
    `sales` INT DEFAULT 0 COMMENT '销量',
    `image` VARCHAR(500) DEFAULT NULL COMMENT '商品图片',
    `description` TEXT DEFAULT NULL COMMENT '商品描述',
    `detail` TEXT DEFAULT NULL COMMENT '商品详情',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0下架 1上架',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品信息表';

-- ----------------------------
-- 5. 订单表
-- ----------------------------
DROP TABLE IF EXISTS `order_info`;
CREATE TABLE `order_info` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    `order_no` VARCHAR(50) NOT NULL COMMENT '订单编号',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `total_amount` DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
    `status` TINYINT DEFAULT 0 COMMENT '状态 0未支付 1已支付 2已发货 3已完成 4已取消 5已退款',
    `address_id` BIGINT DEFAULT NULL COMMENT '收货地址ID',
    `address_info` VARCHAR(500) DEFAULT NULL COMMENT '收货地址快照',
    `remark` VARCHAR(255) DEFAULT NULL COMMENT '备注',
    `pay_time` DATETIME DEFAULT NULL COMMENT '支付时间',
    `ship_time` DATETIME DEFAULT NULL COMMENT '发货时间',
    `receive_time` DATETIME DEFAULT NULL COMMENT '收货时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ----------------------------
-- 6. 订单详情表
-- ----------------------------
DROP TABLE IF EXISTS `order_item`;
CREATE TABLE `order_item` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `product_name` VARCHAR(200) DEFAULT NULL COMMENT '商品名称快照',
    `product_image` VARCHAR(500) DEFAULT NULL COMMENT '商品图片快照',
    `price` DECIMAL(10,2) NOT NULL COMMENT '商品单价',
    `quantity` INT NOT NULL COMMENT '购买数量',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单详情表';

-- ----------------------------
-- 7. 购物车表
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `quantity` INT DEFAULT 1 COMMENT '数量',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_product` (`user_id`, `product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- ----------------------------
-- 8. 收货地址表
-- ----------------------------
DROP TABLE IF EXISTS `address`;
CREATE TABLE `address` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '地址ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `name` VARCHAR(50) NOT NULL COMMENT '收货人姓名',
    `phone` VARCHAR(20) NOT NULL COMMENT '收货人电话',
    `province` VARCHAR(50) DEFAULT NULL COMMENT '省',
    `city` VARCHAR(50) DEFAULT NULL COMMENT '市',
    `district` VARCHAR(50) DEFAULT NULL COMMENT '区',
    `detail` VARCHAR(255) NOT NULL COMMENT '详细地址',
    `is_default` TINYINT DEFAULT 0 COMMENT '是否默认 0否 1是',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收货地址表';

-- ----------------------------
-- 9. 收藏表
-- ----------------------------
DROP TABLE IF EXISTS `collection`;
CREATE TABLE `collection` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_product` (`user_id`, `product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';

-- ----------------------------
-- 10. 商品评价表
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `order_id` BIGINT DEFAULT NULL COMMENT '订单ID',
    `content` TEXT NOT NULL COMMENT '评价内容',
    `rating` TINYINT DEFAULT 5 COMMENT '评分 1-5',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0隐藏 1显示',
    `reply` TEXT DEFAULT NULL COMMENT '管理员回复',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_product_id` (`product_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品评价表';

-- ----------------------------
-- 11. 轮播图表
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '轮播图ID',
    `title` VARCHAR(100) DEFAULT NULL COMMENT '标题',
    `image` VARCHAR(500) NOT NULL COMMENT '图片地址',
    `url` VARCHAR(500) DEFAULT NULL COMMENT '跳转链接',
    `sort` INT DEFAULT 0 COMMENT '排序',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0隐藏 1显示',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='轮播图表';

-- ----------------------------
-- 12. 商品资讯表
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '资讯ID',
    `title` VARCHAR(200) NOT NULL COMMENT '标题',
    `content` TEXT DEFAULT NULL COMMENT '内容',
    `image` VARCHAR(500) DEFAULT NULL COMMENT '封面图',
    `status` TINYINT DEFAULT 1 COMMENT '状态 0隐藏 1显示',
    `view_count` INT DEFAULT 0 COMMENT '浏览量',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品资讯表';

-- ----------------------------
-- 13. 客服聊天表
-- ----------------------------
DROP TABLE IF EXISTS `customer_service`;
CREATE TABLE `customer_service` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `sender_type` TINYINT NOT NULL COMMENT '发送者类型 0用户 1管理员',
    `content` TEXT NOT NULL COMMENT '消息内容',
    `is_read` TINYINT DEFAULT 0 COMMENT '是否已读 0未读 1已读',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客服聊天表';

-- ----------------------------
-- 初始化管理员账号
-- ----------------------------
INSERT INTO `sys_admin` (`username`, `password`, `real_name`) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '超级管理员');

-- 初始化测试用户
INSERT INTO `sys_user` (`username`, `password`, `real_name`, `phone`) VALUES
('test', 'e10adc3949ba59abbe56e057f20f883e', '测试用户', '13800138000');

-- 初始化分类
INSERT INTO `category` (`name`, `description`) VALUES
('生鲜果蔬', '新鲜水果蔬菜'),
('肉禽蛋奶', '新鲜肉类禽蛋奶制品'),
('粮油调味', '米面粮油调味品'),
('零食饮料', '休闲零食和饮料'),
('日用百货', '日常家居用品'),
('个人护理', '洗护护理用品');

-- 初始化轮播图
INSERT INTO `banner` (`title`, `image`, `sort`) VALUES
('新用户专享优惠', 'https://picsum.photos/1200/400?random=1', 1),
('生鲜特价', 'https://picsum.photos/1200/400?random=2', 2),
('满减活动', 'https://picsum.photos/1200/400?random=3', 3);

-- 初始化商品
INSERT INTO `product` (`name`, `category_id`, `price`, `original_price`, `stock`, `sales`, `image`, `description`) VALUES
('红富士苹果 5斤装', 1, 29.90, 39.90, 500, 1200, 'https://picsum.photos/400/400?random=10', '新鲜采摘，甜脆多汁'),
('有机西兰花', 1, 8.90, 12.90, 300, 800, 'https://picsum.photos/400/400?random=11', '有机种植，绿色健康'),
('澳洲进口牛腩', 2, 59.90, 79.90, 200, 600, 'https://picsum.photos/400/400?random=12', '进口原切，肉质鲜嫩'),
('农家土鸡蛋 30枚', 2, 25.90, 32.90, 400, 1500, 'https://picsum.photos/400/400?random=13', '散养土鸡蛋，营养丰富'),
('东北五常大米 10kg', 3, 49.90, 65.90, 350, 900, 'https://picsum.photos/400/400?random=14', '正宗五常稻花香'),
('鲁花花生油 5L', 3, 79.90, 99.90, 250, 700, 'https://picsum.photos/400/400?random=15', '物理压榨，浓香型'),
('乐事薯片 大礼包', 4, 29.90, 39.90, 600, 2000, 'https://picsum.photos/400/400?random=16', '多种口味混搭装'),
('农夫山泉 24瓶装', 4, 28.00, 36.00, 500, 1800, 'https://picsum.photos/400/400?random=17', '天然矿泉水 550ml'),
('维达抽纸 24包', 5, 39.90, 55.90, 400, 1100, 'https://picsum.photos/400/400?random=18', '柔软亲肤，家庭装'),
('蓝月亮洗衣液 3kg', 5, 29.90, 39.90, 350, 950, 'https://picsum.photos/400/400?random=19', '深层洁净，持久留香'),
('海飞丝洗发水 750ml', 6, 35.90, 45.90, 300, 800, 'https://picsum.photos/400/400?random=20', '去屑控油，清爽洁净'),
('舒肤佳沐浴露 720ml', 6, 22.90, 29.90, 350, 700, 'https://picsum.photos/400/400?random=21', '温和洁净，滋润肌肤');

-- 初始化资讯
INSERT INTO `news` (`title`, `content`, `image`) VALUES
('华福超市新店开业啦', '华福超市正式上线，全场满100减20，更多优惠等你来！新用户注册即送优惠券礼包。', 'https://picsum.photos/800/400?random=30'),
('夏季生鲜特惠活动', '夏季时令水果大促销，西瓜、芒果、荔枝等新鲜水果低价抢购，产地直发，新鲜到家。', 'https://picsum.photos/800/400?random=31'),
('会员日活动预告', '每月18号会员日，全场会员专享85折优惠，更有积分翻倍活动，快来参与吧！', 'https://picsum.photos/800/400?random=32');
