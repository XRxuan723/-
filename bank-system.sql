-- 创建数据库
CREATE DATABASE IF NOT EXISTS bank_system CHARACTER SET utf8mb4;
USE bank_system;

-- 管理员表
CREATE TABLE IF NOT EXISTS admin (
    admin_name VARCHAR(20) PRIMARY KEY,
    admin_pwd VARCHAR(20) NOT NULL
);
INSERT INTO admin (admin_name, admin_pwd) VALUES ('admin', 'admin123');

-- 账单表（新增，用于存储交易记录）
CREATE TABLE IF NOT EXISTS bill (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    card_id VARCHAR(20) NOT NULL COMMENT '银行卡号',
    amount DECIMAL(10,2) NOT NULL COMMENT '交易金额',
    type VARCHAR(10) NOT NULL COMMENT '交易类型：存入/支出/转账收入/转账支出',
    trade_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '交易时间',
    INDEX idx_card_id (card_id),
    INDEX idx_trade_time (trade_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='交易账单表';

-- 用户表（确保结构正确）
CREATE TABLE IF NOT EXISTS user_info (
    card_id VARCHAR(20) PRIMARY KEY COMMENT '银行卡号',
    id_card VARCHAR(18) UNIQUE COMMENT '身份证号',
    user_name VARCHAR(50) NOT NULL COMMENT '姓名',
    pwd VARCHAR(20) NOT NULL DEFAULT '123456' COMMENT '密码',
    balance DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '余额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '开户时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表';