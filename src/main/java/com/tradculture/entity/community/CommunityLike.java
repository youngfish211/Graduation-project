package com.tradculture.entity.community;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 动态/评论点赞关系，多态关联
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("community_like")
public class CommunityLike extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    /**
     * POST/COMMENT等
     */
    private String targetType;

    private Long targetId;
}