package org.yurner.tproject.dao.impl;

import cn.hutool.db.Db;
import cn.hutool.db.Entity;
import org.yurner.tproject.dao.UserDao;
import org.yurner.tproject.entity.UserEntity;

import java.sql.SQLException;

public class UserDaoImpl implements UserDao {
    //增删改查
    @Override
    public void save(UserEntity user) throws SQLException {
        Entity entity = Entity.create("user")
                .set("username", user.getUsername())
                .set("email", user.getEmail())
                .set("password", user.getPassword());

        Db.use().insert(entity);
    }

    @Override
    public void update(UserEntity user) {

    }

    @Override
    public void delete(UserEntity user) {

    }
}
