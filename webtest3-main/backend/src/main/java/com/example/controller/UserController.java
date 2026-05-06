package com.example.controller;

import com.example.entity.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/user") // խ������·��
public class UserController {
    @Autowired
    private UserService userService;
    
    /**
     * ����ע������ʹ��@ResponseBody����JSON���ݣ�����ǰ��Ajax����
     */
    @PostMapping("/register")
    @ResponseBody
    public Map<String, Object> register(@RequestBody User user) {
        System.out.println("========== 收到注册请求 ==========");
        System.out.println("用户名: " + user.getUsername());
        
        Map<String, Object> resultMap = new HashMap<>();
        
        try {
            int count = userService.register(user);
            System.out.println("注册结果: " + count);
            
            if (count > 0) {
                resultMap.put("success", true);
                resultMap.put("message", "注册成功");
            } else {
                resultMap.put("success", false);
                resultMap.put("message", "注册失败");
            }
        } catch (Exception e) {
            System.out.println("========== 注册出错 ==========");
            e.printStackTrace();
            resultMap.put("success", false);
            resultMap.put("message", "服务器错误: " + e.getMessage());
        }
        
        return resultMap;
    }
    
    /**
     * �����¼����
     */
    @PostMapping("/login")
    @ResponseBody
    public Map<String, Object> login(@RequestBody User user) {
        Map<String, Object> resultMap = new HashMap<>();
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            resultMap.put("success", true);
            resultMap.put("message", "登录成功");
        } else {
            resultMap.put("success", false);
            resultMap.put("message", "用户名或密码错误");
        }
        return resultMap;
    }
}