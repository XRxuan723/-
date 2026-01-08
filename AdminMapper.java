package com.bank.mapper;

import com.bank.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {
    // 管理员登录
    @Select("SELECT * FROM admin WHERE admin_name=#{adminName} AND admin_pwd=#{adminPwd}")
    Admin adminLogin(Admin admin);
}