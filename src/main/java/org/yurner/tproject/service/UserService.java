package org.yurner.tproject.service;

import org.yurner.tproject.entity.UserEntity;

import java.sql.SQLException;

/**
 * 用户服务接口
 */
public interface UserService {

    void register(UserEntity user) throws SQLException;
}
