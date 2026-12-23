package com.tradculture.entity.recommend;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;

/**
 * 行为事件明细，高频日志可按月分区或归档
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("user_behavior")
public class UserBehavior extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String anonymousId;

    /**
     * VIEW/SEARCH/FAVORITE/ADD_CART/PURCHASE/SHARE/LIKE/DISMISS/NOT_INTERESTED等
     */
    private String eventType;

    private String targetType;

    private Long targetId;

    private String sessionId;

    private String sourcePage;

    private BigDecimal eventValue;
}