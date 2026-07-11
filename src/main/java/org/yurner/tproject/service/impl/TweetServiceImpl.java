package org.yurner.tproject.service.impl;

import org.yurner.tproject.dao.LikeHistoryDao;
import org.yurner.tproject.dao.TweetDao;
import org.yurner.tproject.dao.impl.LikeHistoryDaoImpl;
import org.yurner.tproject.dao.impl.TweetDaoImpl;
import org.yurner.tproject.entity.LikeHistoryEntity;
import org.yurner.tproject.entity.TweetEntity;
import org.yurner.tproject.service.TweetService;

import java.sql.SQLException;
import java.util.List;

/**
 * 实现推特发帖功能的类
 */
public class TweetServiceImpl implements TweetService {
    private TweetDao tweetDao = new TweetDaoImpl();
    private LikeHistoryDao likeHistoryDao = new LikeHistoryDaoImpl();


    // 点赞功能
    @Override
    public Integer likeTweet(String tweetId, String userId) throws SQLException {

        LikeHistoryEntity likeHistory = new LikeHistoryEntity();
        likeHistory.setTweetId(Long.valueOf(tweetId));
        likeHistory.setUserId(Long.valueOf(userId));

        try {
            //保存
            likeHistoryDao.save(likeHistory);
            //点赞成功更新
            tweetDao.updateLikesCount(tweetId);
        }catch(Exception e){

        }
        //获取点赞数量
        TweetEntity byId = tweetDao.getTweetsById(Long.valueOf(tweetId));
        return byId.getLikesCount();
    }

    // 推文数据访问对象
    @Override
    public List<TweetEntity> getTweets(){
        List<TweetEntity> tweets = tweetDao.getTweets();
        return tweets;
    }

    @Override
    public void postTweet(String id, String content, List<String> urls) throws SQLException {
        // 封装推文实体类
        TweetEntity tweetEntity = new TweetEntity();
        tweetEntity.setUserId(id);
        tweetEntity.setContent(content);
        tweetEntity.setMediaUrls(String.join(",", urls));

        // 保存推文到数据库
        tweetDao.save(tweetEntity);

    }


}
