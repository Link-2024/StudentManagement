package com.studentmanagement.service.impl;

import com.studentmanagement.entity.User;
import com.studentmanagement.mapper.UserMapper;
import com.studentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 用户登录验证
     *
     * @param username 用户名
     * @param password 密码
     * @return 验证通过返回用户对象，失败返回null
     */
    @Override
    public User login(String username, String password) {
        // 根据用户名查询用户
        User user = userMapper.findByUsername(username);
        // 验证用户存在且密码匹配
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    /**
     * 用户注册
     *
     * @param user 用户对象
     * @return 注册是否成功
     */
    @Override
    public boolean register(User user) {
        // 检查用户名是否已存在
        if (checkUsernameExists(user.getUsername())) {
            return false;
        }
        // 插入新用户
        return userMapper.insert(user) > 0;
    }

    /**
     * 检查用户名是否存在
     *
     * @param username 用户名
     * @return 存在返回true
     */
    @Override
    public boolean checkUsernameExists(String username) {
        return userMapper.findByUsername(username) != null;
    }
}
