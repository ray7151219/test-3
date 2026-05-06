-- =============================================
-- SSM 登录注册实验 - 数据库初始化脚本
-- 说明：在 MySQL 中运行此脚本即可创建所需表
-- =============================================

-- 1. 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS ssm_experiment 
DEFAULT CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- 2. 切换到该数据库
USE ssm_experiment;

-- 3. 删除旧表（谨慎使用，确保数据已备份）
DROP TABLE IF EXISTS `user`;

-- 4. 创建用户表
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(255) NOT NULL COMMENT '密码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户信息表';

-- 5. （可选）插入一条测试数据，密码是 123456
-- INSERT INTO `user` (`username`, `password`) VALUES ('test', '123456');