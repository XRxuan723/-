-- 创建数据库
CREATE DATABASE IF NOT EXISTS invoice_db DEFAULT CHARACTER SET utf8mb4;
USE invoice_db;

-- 创建发票表
CREATE TABLE IF NOT EXISTS invoice (
                                       id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
                                       invoice_no VARCHAR(50) NOT NULL COMMENT '发票号码',
    invoice_code VARCHAR(50) COMMENT '发票代码',
    amount DECIMAL(10,2) COMMENT '金额',
    invoice_date VARCHAR(20) COMMENT '开票日期',
    seller VARCHAR(100) COMMENT '销售方',
    buyer VARCHAR(100) COMMENT '购买方',
    image_path VARCHAR(255) COMMENT '图片路径',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间'
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='发票信息表';


