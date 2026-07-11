package org.yurner.tproject.entity;

import java.util.Date;

import lombok.Data;
import lombok.ToString;

/**
 * 评论实体类
 */
@Data
@ToString
public class CommentsEntity {
    private Long id;
    private Long tweetId;
    private Long userId;
    private String content;
    private Long parentCommentId;
    private Date createdAt;
}
