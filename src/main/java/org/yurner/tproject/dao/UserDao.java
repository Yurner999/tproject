package org.yurner.tproject.dao;

import org.yurner.tproject.entity.UserEntity;

import java.sql.SQLException;

/**
 * 用户连接数据库
 */
public interface UserDao {
    void save(UserEntity user) throws SQLException;
    void update(UserEntity user);
    void delete(UserEntity user);
}
