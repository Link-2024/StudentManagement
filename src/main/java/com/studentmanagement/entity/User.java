package com.studentmanagement.entity;

import lombok.Data;

import java.util.Date;

/**
 * 用户实体类
 * 用于登录注册功能
 */
@Data
public class User {

    /**
     * 用户ID，主键
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
