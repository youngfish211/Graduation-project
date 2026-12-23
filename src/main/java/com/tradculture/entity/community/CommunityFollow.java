package com.tradculture.entity.community;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 用户关注关系
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("community_follow")
public class CommunityFollow extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long followerId;

    private Long followeeId;
}