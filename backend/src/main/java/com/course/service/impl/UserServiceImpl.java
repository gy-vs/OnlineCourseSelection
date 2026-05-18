package com.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.entity.User;
import com.course.mapper.UserMapper;
import com.course.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Base64;

/**
 * 用户服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public User login(String username, String password, String role) {
        // 解码前端Base64加密的密码
        String decodedPassword;
        try {
            decodedPassword = new String(Base64.getDecoder().decode(password));
        } catch (Exception e) {
            log.warn("密码解码失败: username={}", username);
            return null;
        }

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username)
               .eq(User::getPassword, decodedPassword)
               .eq(User::getRole, role);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            log.warn("登录失败: username={}, role={}", username, role);
            return null;
        }
        log.info("用户登录成功: username={}, role={}", username, role);
        return user;
    }
}
