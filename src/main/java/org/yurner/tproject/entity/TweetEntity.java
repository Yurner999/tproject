package org.yurner.tproject.entity;

import lombok.Data;
import lombok.ToString;

import java.util.Date;

/**
 * 推文实体类
 */
@Data
@ToString
public class TweetEntity {
    private String id;
    private String userId;
    private String content;
    private String mediaUrls;
    Integer likesCount;
    Integer commentCount;
    Integer retweetCount;
    private Date createdAt;

    //头像和昵称
    private String avatarUrl;
    private String username;
}
