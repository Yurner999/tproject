package org.yurner.tproject.service;

import org.yurner.tproject.entity.CommentsEntity;

import java.util.List;

public interface CommentService {
    /**
     *
     * @param tweetId
     * @return
     */
    List<CommentsEntity> getCommentsByTweetId(String tweetId);

    //新增评论
    void save(CommentsEntity commentsEntity);
}
