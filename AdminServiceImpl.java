package com.bank.service.impl;

import com.bank.entity.User;
import com.bank.mapper.BillMapper;
import com.bank.mapper.UserMapper;
import com.bank.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private BillMapper billMapper;

    @Override
    public BigDecimal getTodayIn() {
        return billMapper.getTodayIn();
    }

    @Override
    public BigDecimal getTodayOut() {
        return billMapper.getTodayOut();
    }

    @Override
    public BigDecimal getTotalBalance() {
        return userMapper.getTotalBalance();
    }

    @Override
    public Map<String, BigDecimal> getUserTrade(String cardId) {
        Map<String, BigDecimal> res = new HashMap<>();
        res.put("userIn", billMapper.getUserIn(cardId));
        res.put("userOut", billMapper.getUserOut(cardId));
        User user = userMapper.getUserByCardId(cardId);
        res.put("balance", (user != null) ? user.getBalance() : BigDecimal.ZERO);
        return res;
    }
}