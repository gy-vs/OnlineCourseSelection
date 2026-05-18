package com.course.controller;

import com.course.common.Result;
import com.course.dto.LoginRequest;
import com.course.entity.User;
import com.course.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<User> login(@Valid @RequestBody LoginRequest request) {
        User user = userService.login(request.getUsername(), request.getPassword(), request.getRole());
        if (user == null) {
            return Result.error("用户名或密码错误，或角色不匹配");
        }
        // 不返回密码
        user.setPassword(null);
        return Result.success(user);
    }
}
