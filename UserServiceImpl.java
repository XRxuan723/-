package com.bank.service.impl;

import com.bank.entity.Bill;
import com.bank.entity.User;
import com.bank.mapper.BillMapper;
import com.bank.mapper.UserMapper;
import com.bank.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Date;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private BillMapper billMapper;

    // 开户接口（无修改）
    @Override
    public boolean openAccount(String cardId, String idCard, String userName) {
        if (userMapper.getUserByCardId(cardId) != null) return false;
        if (userMapper.getUserByIdCard(idCard) != null) return false;

        User user = new User();
        user.setCardId(cardId);
        user.setIdCard(idCard);
        user.setUserName(userName);
        user.setPwd("123456");
        user.setBalance(BigDecimal.ZERO);
        return userMapper.insertUser(user) > 0;
    }

    // 登录接口（无修改）
    @Override
    public User userLogin(String cardId, String pwd) {
        User user = userMapper.getUserByCardId(cardId);
        if (user == null || !user.getPwd().equals(pwd)) return null;
        if (user.getPwd().equals("123456")) return null;
        return user;
    }

    // 存款接口（无修改）
    @Override
    @Transactional
    public boolean deposit(String cardId, BigDecimal amount) {
        User user = userMapper.getUserByCardId(cardId);
        if (user == null || amount.compareTo(BigDecimal.ZERO) <= 0 || !isUserRegistered(cardId)) {
            return false;
        }
        BigDecimal newBalance = user.getBalance().add(amount);
        boolean updateSuccess = userMapper.updateBalance(cardId, newBalance) > 0;
        if (updateSuccess) {
            Bill bill = new Bill();
            bill.setCardId(cardId);
            bill.setAmount(amount);
            bill.setType("存入");
            bill.setTradeTime(new Date());
            billMapper.insertBill(bill);
        }
        return updateSuccess;
    }

    // 取款接口（无修改）
    @Override
    @Transactional
    public boolean withdraw(String cardId, BigDecimal amount) {
        User user = userMapper.getUserByCardId(cardId);
        if (user == null || amount.compareTo(BigDecimal.ZERO) <= 0
                || user.getBalance().compareTo(amount) < 0 || !isUserRegistered(cardId)) {
            return false;
        }
        BigDecimal newBalance = user.getBalance().subtract(amount);
        boolean updateSuccess = userMapper.updateBalance(cardId, newBalance) > 0;
        if (updateSuccess) {
            Bill bill = new Bill();
            bill.setCardId(cardId);
            bill.setAmount(amount);
            bill.setType("支出");
            bill.setTradeTime(new Date());
            billMapper.insertBill(bill);
        }
        return updateSuccess;
    }

    // 转账接口（无修改，保持精准提示）
    @Override
    @Transactional
    public String transfer(String fromCard, String toCard, BigDecimal amount) {
        User fromUser = userMapper.getUserByCardId(fromCard);
        User toUser = userMapper.getUserByCardId(toCard);

        if (toUser == null) return "转入卡号不存在";
        if (fromUser == null) return "转出卡号不存在";
        if (amount.compareTo(BigDecimal.ZERO) <= 0) return "转账金额非法";
        if (fromUser.getBalance().compareTo(amount) < 0) return "转出方余额不足";
        if (!isUserRegistered(fromCard)) return "转出方未注册";
        if (!isUserRegistered(toCard)) return "转入方未注册";

        userMapper.updateBalance(fromCard, fromUser.getBalance().subtract(amount));
        userMapper.updateBalance(toCard, toUser.getBalance().add(amount));

        Bill fromBill = new Bill();
        fromBill.setCardId(fromCard);
        fromBill.setAmount(amount);
        fromBill.setType("转账支出");
        fromBill.setTradeTime(new Date());
        billMapper.insertBill(fromBill);

        Bill toBill = new Bill();
        toBill.setCardId(toCard);
        toBill.setAmount(amount);
        toBill.setType("转账收入");
        toBill.setTradeTime(new Date());
        billMapper.insertBill(toBill);

        return "success";
    }

    // 根据卡号查用户（无修改）
    @Override
    public User getUserByCardId(String cardId) {
        return userMapper.getUserByCardId(cardId);
    }

    // 根据身份证查用户（无修改）
    @Override
    public User getUserByIdCard(String idCard) {
        return userMapper.getUserByIdCard(idCard);
    }

    // 管理员修改密码（无修改）
    @Override
    public boolean updateUserPwd(String cardId, String newPwd) {
        User user = userMapper.getUserByCardId(cardId);
        return (user != null) && (userMapper.updateUserPwd(cardId, newPwd) > 0);
    }

    // 判断是否注册（无修改）
    @Override
    public boolean isUserRegistered(String cardId) {
        User user = userMapper.getUserByCardId(cardId);
        return user != null && !user.getPwd().equals("123456");
    }

    // 注册接口（新增userName参数，更新用户名）
    @Override
    public boolean userRegister(String userName, String idCard, String initPwd, String newPwd) {
        User user = userMapper.getUserByIdCard(idCard);
        // 未开户
        if (user == null) {
            return false;
        }
        // 初始密码错误
        if (!user.getPwd().equals(initPwd)) {
            return false;
        }
        // 新增：更新用户名
        userMapper.updateUserName(user.getCardId(), userName);
        // 修改密码
        return userMapper.updateUserPwd(user.getCardId(), newPwd) > 0;
    }
}