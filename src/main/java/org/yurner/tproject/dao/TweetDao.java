package org.yurner.tproject.dao;

import org.yurner.tproject.entity.TweetEntity;

import java.sql.SQLException;
import java.util.List;

public interface TweetDao {
    // 保存推特实体
    void save(TweetEntity tweetEntity) throws SQLException;

    List<TweetEntity> getTweets();

    TweetEntity getTweetsById(Long tweetId) throws SQLException;

    // 点赞成功后更新点赞数
    void updateLikesCount(String tweetId) throws SQLException;
}
