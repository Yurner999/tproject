package org.yurner.tproject.entity;

import lombok.Data;

@Data
public class LikeHistoryEntity {
    private Long id;
    private Long userId;
    private Long tweetId;
}
