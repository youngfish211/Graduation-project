package com.tradculture.entity.message;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalTime;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("push_preference")
public class PushPreference extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String category;

    private Integer enabled;

    private LocalTime quietStart;

    private LocalTime quietEnd;

    private Integer dailyLimit;
}