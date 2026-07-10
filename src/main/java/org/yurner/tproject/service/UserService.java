package org.yurner.tproject.service;

import org.yurner.tproject.entity.UserEntity;

import java.sql.SQLException;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     *用户注册
     */
    void register(UserEntity user) throws SQLException;

    /**
     *用户登录
     */
    UserEntity login(String usernameOrEmail, String password) throws SQLException;
}
