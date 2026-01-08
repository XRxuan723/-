package com.bank.service;

import com.bank.entity.User;
import java.math.BigDecimal;

public interface UserService {
    // 原有方法（无修改）
    boolean openAccount(String cardId, String idCard, String userName);
    User userLogin(String cardId, String pwd);
    boolean deposit(String cardId, BigDecimal amount);
    boolean withdraw(String cardId, BigDecimal amount);
    String transfer(String fromCard, String toCard, BigDecimal amount); // 保持String返回值
    User getUserByCardId(String cardId);
    User getUserByIdCard(String idCard);
    boolean updateUserPwd(String cardId, String newPwd);
    boolean isUserRegistered(String cardId);

    // 新增：注册方法添加userName参数
    boolean userRegister(String userName, String idCard, String initPwd, String newPwd);
}