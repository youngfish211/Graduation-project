package com.tradculture.entity.community;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 用户动态主体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("community_post")
public class CommunityPost extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String content;

    private Integer visibility;

    private Integer status;

    private Integer likeCount;

    private Integer commentCount;

    @TableLogic
    private LocalDateTime deletedAt;
}