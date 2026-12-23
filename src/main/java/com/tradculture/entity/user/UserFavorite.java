package com.tradculture.entity.user;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 统一收藏表，多态关联由业务层校验
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("user_favorite")
public class UserFavorite extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    /**
     * 商品/文化资源/文物/展览/帖子等
     */
    private String targetType;

    private Long targetId;
}