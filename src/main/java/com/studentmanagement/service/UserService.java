package com.studentmanagement.service;

import com.studentmanagement.entity.User;

/**
 * 用户服务接口
 * 处理用户登录注册相关业务
 */
public interface UserService {

    /**
     * 用户登录
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录成功返回用户对象，失败返回null
     */
    User login(String username, String password);

    /**
     * 用户注册
     *
     * @param user 用户对象
     * @return 注册是否成功
     */
    boolean register(User user);

    /**
     * 检查用户名是否存在
     *
     * @param username 用户名
     * @return 存在返回true，不存在返回false
     */
    boolean checkUsernameExists(String username);
}
