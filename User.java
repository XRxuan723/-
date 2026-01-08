package com.bank.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class User {
    private String cardId;    // 卡号
    private String idCard;    // 身份证号
    private String userName;  // 姓名
    private String pwd;       // 密码
    private BigDecimal balance; // 余额（类型为BigDecimal）
    private Date createTime;  // 开户时间
}