package db;

import org.junit.jupiter.api.Test;
import org.yurner.tproject.dao.impl.UserDaoImpl;
import org.yurner.tproject.entity.UserEntity;

import java.sql.SQLException;

/**
 * 用户数据访问对象测试类
 */
public class UserDaoTest {
    @Test
    void UserDaoTest() throws SQLException {
        UserDaoImpl userDao = new UserDaoImpl();
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername("yurner3");
        userEntity.setPassword("yurner");
        userEntity.setEmail("yurner@example3.com");
        userDao.save(userEntity);
    }
}
