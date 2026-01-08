package com.bank.mapper;

import com.bank.entity.Bill;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.math.BigDecimal;

/**
 * 账单Mapper（新增）
 */
@Mapper
public interface BillMapper {
    // 新增账单记录
    @Insert("INSERT INTO bill (card_id, amount, type, trade_time) VALUES (#{cardId}, #{amount}, #{type}, #{tradeTime})")
    int insertBill(Bill bill);

    // 查询今日存入总额
    @Select("SELECT IFNULL(SUM(amount), 0) FROM bill WHERE type = '存入' AND DATE(trade_time) = CURDATE()")
    BigDecimal getTodayIn();

    // 查询今日支出总额
    @Select("SELECT IFNULL(SUM(amount), 0) FROM bill WHERE type = '支出' AND DATE(trade_time) = CURDATE()")
    BigDecimal getTodayOut();

    // 查询指定用户存入总额（含转账收入）
    @Select("SELECT IFNULL(SUM(amount), 0) FROM bill WHERE card_id = #{cardId} AND type IN ('存入', '转账收入')")
    BigDecimal getUserIn(String cardId);

    // 查询指定用户支出总额（含转账支出）
    @Select("SELECT IFNULL(SUM(amount), 0) FROM bill WHERE card_id = #{cardId} AND type IN ('支出', '转账支出')")
    BigDecimal getUserOut(String cardId);
}