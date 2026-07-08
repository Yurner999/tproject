package db;

import cn.hutool.db.Db;
import cn.hutool.db.Entity;
import cn.hutool.db.ds.DSFactory;
import org.junit.jupiter.api.Test;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class DsTest {
    /**
     * 测试获取连接
     */
    @Test
    public void testGetConnection() throws SQLException {
        // 测试获取默认数据源的连接
        DataSource dataSource = DSFactory.get();
        System.out.println(dataSource.getConnection());

        //查询“user”表
        List<Entity> user = Db.use().findAll("user");
        System.out.println(user);
    }
}
