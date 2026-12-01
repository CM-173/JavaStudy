package com.example.day31springbootnew.service;

import com.example.day31springbootnew.entity.User;
import com.example.day31springbootnew.exception.BusinessException;
import com.example.day31springbootnew.mapper.UserMapper;
import com.example.day31springbootnew.util.JwtUtil;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;   // ← 新增

    public AuthService(UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        // ← 改这里：equals → matches
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        return JwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
    }
}