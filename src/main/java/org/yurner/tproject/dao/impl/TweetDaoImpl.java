package org.yurner.tproject.dao.impl;

import cn.hutool.db.Db;
import cn.hutool.db.Entity;
import org.yurner.tproject.dao.TweetDao;
import org.yurner.tproject.entity.TweetEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 推文数据访问对象实现类
 */
public class TweetDaoImpl implements TweetDao {
    @Override
    public TweetEntity getTweetsById(Long tweetId) throws SQLException {
        List<TweetEntity> query = Db.use()
                .query("select t.*,u.avatar_url,u.username from " +
                                "tweet t LEFT JOIN user u ON t.user_id = u.id " +
                                "where t.id = ?",
                        TweetEntity.class,
                        tweetId);
        if (query != null && query.size() == 1) {
            return query.get(0);
        }
        return null;
    }

    //实现更新点赞数
    @Override
    public void updateLikesCount(String tweetId) throws SQLException {
        //更新
        Db.use().execute("update tweet set likes_count = likes_count + 1 where id = ?", tweetId);
    }

    //获取推文数据
    @Override
    public List<TweetEntity> getTweets(){
        try {
            List<TweetEntity> query = Db.use()
                    .query("select t.*,u.avatar_url,u.username from " +
                                    "tweet t LEFT JOIN user u ON t.user_id = u.id " +
                                    "order by t.created_at desc limit 5",
                            TweetEntity.class);
            return query;
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 保存推文实体到数据库中
     * @param tweet 要保存的推文实体
     */
    @Override
    public void save(TweetEntity tweet) throws SQLException {
        Entity entity = Entity.create("tweet")
                .set("user_id", tweet.getUserId())
                .set("content", tweet.getContent())
                .set("media_urls", tweet.getMediaUrls());

        Db.use().insert(entity);
    }
}
