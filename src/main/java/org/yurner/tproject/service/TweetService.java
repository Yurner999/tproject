package org.yurner.tproject.service;

import org.yurner.tproject.entity.TweetEntity;

import java.sql.SQLException;
import java.util.List;

/**
 * 推特发帖功能的接口
 */
public interface TweetService {


    void postTweet(String id, String content, List<String> urls) throws SQLException;

    List<TweetEntity> getTweets() throws SQLException;


    Integer likeTweet(String tweetId, String userId) throws SQLException;
}
