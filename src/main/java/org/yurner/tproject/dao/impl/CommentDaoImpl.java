package org.yurner.tproject.dao.impl;

import cn.hutool.db.Db;

import java.sql.SQLException;
import java.util.List;

import cn.hutool.db.Entity;
import org.yurner.tproject.dao.CommentDao;
import org.yurner.tproject.entity.CommentsEntity;

import static cn.hutool.json.XMLTokener.entity;

public class CommentDaoImpl implements CommentDao {
    @Override
    public List<CommentsEntity> getAllCommentsByTweetId(Long tweetId) {
        try{
            java.util.List<CommentsEntity> query = Db.use()
                    .query("select * from comments where tweet_id = ?"
                            , CommentsEntity.class
                            , tweetId);

            return query;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void save(CommentsEntity comment) {
        Entity entity = Entity.create("comments")
                .set("tweet_id", comment.getTweetId())
                .set("user_id", comment.getUserId())
                .set("content", comment.getContent())
                .set("parent_comment_id", comment.getParentCommentId());

        try {
            Db.use().insert(entity);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
