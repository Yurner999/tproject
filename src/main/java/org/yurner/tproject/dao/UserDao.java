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

    /**
     *查询数据库的账号密码
     */
    UserEntity getEmailAndPassword(String usernameOrEmail, String password) throws SQLException;
}
