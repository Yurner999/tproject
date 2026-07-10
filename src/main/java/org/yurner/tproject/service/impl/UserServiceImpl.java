package org.yurner.tproject.service.impl;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.MD5;
import org.yurner.tproject.dao.UserDao;
import org.yurner.tproject.dao.impl.UserDaoImpl;
import org.yurner.tproject.entity.UserEntity;
import org.yurner.tproject.service.UserService;

import java.sql.SQLException;

public class UserServiceImpl implements UserService {

    /**
     *用户登录的实现
     */
    @Override
    public UserEntity login(String usernameOrEmail, String password){
        //去数据库查用户
        UserDaoImpl userDao = new UserDaoImpl();

        String md5 = SecureUtil.md5(password);
        UserEntity userEntity = userDao.getEmailAndPassword(usernameOrEmail, md5);
        return userEntity;
    }

    /**
     *用户注册的实现
     */
    @Override
    public void register(UserEntity user) throws SQLException {
        UserDaoImpl userDao = new UserDaoImpl();

        //数据再加工
        String password = user.getPassword();
        user.setPassword(SecureUtil.md5(password));

        //保存用户数据到数据库
        userDao.save(user);
    }


}
