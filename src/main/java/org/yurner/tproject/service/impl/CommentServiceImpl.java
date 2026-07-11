package org.yurner.tproject.service.impl;

import org.yurner.tproject.dao.impl.CommentDaoImpl;
import org.yurner.tproject.entity.CommentsEntity;
import org.yurner.tproject.service.CommentService;

import java.util.List;

public class CommentServiceImpl implements CommentService {

    private CommentDaoImpl commentDao = new CommentDaoImpl();
    /**
     * 获取评论列表
     * @param tweetId
     * @return
     */
    @Override
    public List<CommentsEntity> getCommentsByTweetId(String tweetId) {
        List<CommentsEntity> comments = commentDao.getAllCommentsByTweetId(Long.parseLong(tweetId));
        return comments;
    }

    @Override
    public void save(CommentsEntity commentsEntity) {
        commentDao.save(commentsEntity);
    }

}
