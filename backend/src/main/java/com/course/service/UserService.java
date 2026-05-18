package com.course.service;

import com.course.entity.User;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 用户登录
     *
     * @param username 用户名
     * @param password 密码
     * @param role     角色
     * @return 用户信息，登录失败返回null
     */
    User login(String username, String password, String role);
}
