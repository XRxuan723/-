package com.bank.service;

import java.math.BigDecimal;
import java.util.Map;

public interface AdminService {
    // 今日存入总额
    BigDecimal getTodayIn();

    // 今日支出总额
    BigDecimal getTodayOut();

    // 银行总余额
    BigDecimal getTotalBalance();

    // 用户交易统计
    Map<String, BigDecimal> getUserTrade(String cardId);
}