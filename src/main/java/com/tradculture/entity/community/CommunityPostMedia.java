package com.tradculture.entity.community;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 动态图片或视频附件
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("community_post_media")
public class CommunityPostMedia extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long postId;

    private Long fileId;

    private Integer mediaType;

    private Integer sortNo;
}