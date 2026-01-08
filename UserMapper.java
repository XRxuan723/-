package com.bank.mapper;

import com.bank.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.math.BigDecimal;

@Mapper
public interface UserMapper {
    // 根据卡号查询用户
    @Select("SELECT * FROM user_info WHERE card_id = #{cardId}")
    User getUserByCardId(String cardId);

    // 根据身份证号查询用户
    @Select("SELECT * FROM user_info WHERE id_card = #{idCard}")
    User getUserByIdCard(String idCard);

    // 开户新增用户
    @Insert("INSERT INTO user_info (card_id, id_card, user_name, pwd, balance) VALUES (#{cardId}, #{idCard}, #{userName}, '123456', 0.00)")
    int insertUser(User user);

    // 更新余额
    @Update("UPDATE user_info SET balance = #{balance} WHERE card_id = #{cardId}")
    int updateBalance(String cardId, BigDecimal balance);

    // 修改密码
    @Update("UPDATE user_info SET pwd = #{newPwd} WHERE card_id = #{cardId}")
    int updateUserPwd(String cardId, String newPwd);

    // 新增：更新用户名
    @Update("UPDATE user_info SET user_name = #{userName} WHERE card_id = #{cardId}")
    int updateUserName(@Param("cardId") String cardId, @Param("userName") String userName);

    // 查询总余额
    @Select("SELECT IFNULL(SUM(balance), 0) FROM user_info")
    BigDecimal getTotalBalance();
}