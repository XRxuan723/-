package com.bank.controller;

import com.bank.service.AdminService;
import com.bank.service.UserService;
import com.bank.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {
    @Autowired
    private UserService userService;
    @Autowired
    private AdminService adminService;

    // 管理员登录
    @PostMapping("/login")
    public Result<String> adminLogin(@RequestParam String adminName, @RequestParam String adminPwd) {
        return ("admin".equals(adminName) && "admin123".equals(adminPwd))
                ? Result.success("登录成功！")
                : Result.error("用户名或密码错误！");
    }

    // 开户
    @PostMapping("/openAccount")
    public Result<String> openAccount(@RequestParam String cardId, @RequestParam String idCard, @RequestParam String userName) {
        boolean flag = userService.openAccount(cardId, idCard, userName);
        return flag ? Result.success("开户成功！初始密码：123456") : Result.error("开户失败，卡号/身份证号已存在！");
    }

    // 今日存入总额
    @GetMapping("/todayIn")
    public Result<BigDecimal> getTodayIn() {
        return Result.success(adminService.getTodayIn());
    }

    // 今日支出总额
    @GetMapping("/todayOut")
    public Result<BigDecimal> getTodayOut() {
        return Result.success(adminService.getTodayOut());
    }

    // 银行总余额
    @GetMapping("/totalBalance")
    public Result<BigDecimal> getTotalBalance() {
        return Result.success(adminService.getTotalBalance());
    }

    // 用户交易统计
    @GetMapping("/userTrade/{cardId}")
    public Result<Map<String, BigDecimal>> getUserTrade(@PathVariable String cardId) {
        Map<String, BigDecimal> data = adminService.getUserTrade(cardId);
        return Result.success(data);
    }

    // 修改用户密码
    @PostMapping("/updateUserPwd")
    public Result<String> updateUserPwd(@RequestParam String cardId, @RequestParam String newPwd) {
        if (cardId == null || cardId.isEmpty()) {
            return Result.error("用户卡号不能为空！");
        }
        if (newPwd == null || newPwd.isEmpty() || newPwd.length() < 6) {
            return Result.error("新密码不少于6位！");
        }
        boolean flag = userService.updateUserPwd(cardId, newPwd);
        return flag ? Result.success("密码修改成功！") : Result.error("密码修改失败，卡号不存在！");
    }
}