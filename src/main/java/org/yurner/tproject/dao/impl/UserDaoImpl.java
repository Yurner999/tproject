package org.yurner.tproject.dao.impl;

import cn.hutool.db.Db;
import cn.hutool.db.Entity;
import org.yurner.tproject.dao.UserDao;
import org.yurner.tproject.entity.UserEntity;

import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {
    /**
     * 增加逻辑
     */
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


    /**
     * 根据邮箱和密码查询用户
     */
    @Override
    public UserEntity getEmailAndPassword(String usernameOrEmail, String md5){
        try{
            List<UserEntity> result = Db.use()
                    .query("select * from user where (username = ? or email = ?) and password = ?"
                            , UserEntity.class
                            ,usernameOrEmail, usernameOrEmail, md5);

            if (result != null && !result.isEmpty()){
                return result.get(0);
            }
        }catch(Exception e){
        }
        return null;
    }
}
