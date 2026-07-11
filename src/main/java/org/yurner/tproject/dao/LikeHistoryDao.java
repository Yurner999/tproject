package org.yurner.tproject.dao;

import org.yurner.tproject.entity.LikeHistoryEntity;

import java.sql.SQLException;

public interface LikeHistoryDao {
    // 点赞记录持久化
    void save(LikeHistoryEntity likeHistory) throws SQLException;
}
