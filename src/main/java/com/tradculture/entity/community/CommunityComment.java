package com.tradculture.entity.community;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 动态评论及回复
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("community_comment")
public class CommunityComment extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long postId;

    private Long userId;

    private Long parentId;

    private String content;

    private Integer status;

    @TableLogic
    private LocalDateTime deletedAt;
}