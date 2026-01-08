package com.bank.controller;

import com.bank.entity.User;
import com.bank.service.UserService;
import com.bank.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    @Autowired
    private UserService userService;

    // 核心修改：登录接口（区分“卡号未开户”“未注册”“密码错误”）
    @PostMapping("/login")
    public Result<User> userLogin(@RequestParam String cardId, @RequestParam String pwd) {
        // 1. 先查询卡号是否存在
        User existUser = userService.getUserByCardId(cardId);
        // 1.1 卡号不存在 → 提示“卡号未开户”
        if (existUser == null) {
            return Result.error("登录失败：该卡号未开户！");
        }
        // 1.2 卡号存在，执行登录校验
        User user = userService.userLogin(cardId, pwd);
        if (user != null) {
            return Result.success(user); // 登录成功
        } else if (existUser.getPwd().equals("123456")) {
            return Result.error("登录失败：你还未注册！请先完成注册"); // 未注册
        } else {
            return Result.error("登录失败：密码错误！"); // 密码错误
        }
    }

    // 以下接口完全无修改
    @PostMapping("/deposit")
    public Result<String> deposit(@RequestParam String cardId, @RequestParam BigDecimal amount) {
        boolean flag = userService.deposit(cardId, amount);
        return flag ? Result.success("存款成功！") : Result.error("存款失败：卡号不存在/金额非法/未注册");
    }

    @PostMapping("/withdraw")
    public Result<String> withdraw(@RequestParam String cardId, @RequestParam BigDecimal amount) {
        boolean flag = userService.withdraw(cardId, amount);
        return flag ? Result.success("取款成功！") : Result.error("取款失败：卡号不存在/金额非法/余额不足/未注册");
    }

    @PostMapping("/transfer")
    public Result<String> transfer(@RequestParam String fromCard, @RequestParam String toCard, @RequestParam BigDecimal amount) {
        String result = userService.transfer(fromCard, toCard, amount);
        if ("success".equals(result)) {
            return Result.success("转账成功！");
        } else {
            return Result.error("转账失败：" + result);
        }
    }

    @GetMapping("/info/{cardId}")
    public Result<User> getUserInfo(@PathVariable String cardId) {
        User user = userService.getUserByCardId(cardId);
        return user != null ? Result.success(user) : Result.error("用户不存在！");
    }

    @PostMapping("/register")
    public Result<String> userRegister(
            @RequestParam String userName,
            @RequestParam String idCard,
            @RequestParam String initPwd,
            @RequestParam String newPwd) {
        if (userName == null || userName.isEmpty()) {
            return Result.error("用户名不能为空！");
        }
        if (idCard == null || idCard.isEmpty()) {
            return Result.error("身份证号不能为空！");
        }
        if (initPwd == null || initPwd.isEmpty()) {
            return Result.error("初始密码不能为空！");
        }
        if (newPwd == null || newPwd.isEmpty() || newPwd.length() < 6) {
            return Result.error("新密码不少于6位！");
        }
        boolean flag = userService.userRegister(userName, idCard, initPwd, newPwd);
        if (flag) {
            return Result.success("注册成功！请使用新密码登录");
        } else if (userService.getUserByIdCard(idCard) == null) {
            return Result.error("注册失败，该身份证号未开户！");
        } else {
            return Result.error("注册失败，初始密码错误！");
        }
    }
}