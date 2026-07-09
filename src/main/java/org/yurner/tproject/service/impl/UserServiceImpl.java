package org.yurner.tproject.service.impl;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.MD5;
import org.yurner.tproject.dao.UserDao;
import org.yurner.tproject.dao.impl.UserDaoImpl;
import org.yurner.tproject.entity.UserEntity;
import org.yurner.tproject.service.UserService;

import java.sql.SQLException;

public class UserServiceImpl implements UserService {
    @Override
    public void register(UserEntity user) throws SQLException {
        UserDaoImpl userDao = new UserDaoImpl();

        //数据再加工
        String password = user.getPassword();
        String md5 = SecureUtil.md5(password);
        user.setPassword(md5);

        //保存用户数据到数据库
        userDao.save(user);
    }
}
