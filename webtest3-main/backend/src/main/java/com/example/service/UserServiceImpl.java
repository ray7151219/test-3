package com.example.service;

import com.example.dao.UserDao;
import com.example.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service // 声明为Service层的Bean，由Spring管理
public class UserServiceImpl implements UserService {
    @Autowired // 自动注入DAO接口的代理对象
    private UserDao userDao;
    
    @Override
    public int register(User user) {
        // 可在此处添加业务逻辑，如密码加密、判断用户是否已存在等
        return userDao.insertUser(user);
    }
    
    @Override
    public User login(String username, String password) {
        User user = userDao.findUserByUsername(username);
        // 如果用户存在且密码匹配，则返回用户对象，否则返回null
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}