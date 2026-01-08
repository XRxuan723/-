package com.bank.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 账单实体类（新增）
 */
@Data
public class Bill {
    private Integer id;         // 主键ID
    private String cardId;      // 银行卡号
    private BigDecimal amount;  // 交易金额
    private String type;        // 交易类型：存入/支出/转账收入/转账支出
    private Date tradeTime;     // 交易时间
}