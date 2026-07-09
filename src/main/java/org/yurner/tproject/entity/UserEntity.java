package org.yurner.tproject.entity;

import lombok.Data;

import java.util.Date;

/**
 * 用户实体类
 */
@Data
public class UserEntity{
    private String id;
    private String username;
    private String email;
    private String password;
    private String avatarUrl;
    private String bio;
    private Date createdAt;
    // 其他属性...
    // 构造方法、getter和setter...
}
