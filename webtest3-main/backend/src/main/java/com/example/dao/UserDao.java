package com.example.dao;

import com.example.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserDao {
    // 注册用户
    int insertUser(User user);
    // 根据用户名查询用户
    User findUserByUsername(@Param("username") String username);
}