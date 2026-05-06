package com.example.service;

import com.example.entity.User;

public interface UserService {
    // 用户注册
    int register(User user);
    // 用户登录验证
    User login(String username, String password);
}