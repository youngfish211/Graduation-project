package com.tradculture.entity.marketing;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 活动适用商品
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("promotion_product")
public class PromotionProduct extends BaseEntity {
    @TableId
    private Long promotionId;

    @TableField
    private Long productId;
}