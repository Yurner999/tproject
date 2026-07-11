package org.yurner.tproject.dao;

import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yurner.tproject.entity.CommentsEntity;

import java.io.IOException;
import java.sql.SQLException;

public interface CommentDao {
    /**
     * 获取所有评论数据
     */
    List<CommentsEntity> getAllCommentsByTweetId(Long tweetId);

    /**
     * 保存评论
     */
    void save(CommentsEntity comment);
}
