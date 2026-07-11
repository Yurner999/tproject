package org.yurner.tproject.dao.impl;

import cn.hutool.db.Db;
import cn.hutool.db.Entity;
import org.yurner.tproject.dao.LikeHistoryDao;
import org.yurner.tproject.entity.LikeHistoryEntity;

import java.sql.SQLException;

public class LikeHistoryDaoImpl implements LikeHistoryDao {
    // 实现点赞记录持久化
    @Override
    public void save(LikeHistoryEntity likeHistory) throws SQLException {
        Entity entity = Entity.create("like_history")
                .set("user_id", likeHistory.getUserId())
                .set("tweet_id", likeHistory.getTweetId());
        Db.use().insert(entity);
    }
}
