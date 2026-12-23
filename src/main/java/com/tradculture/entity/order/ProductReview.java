package com.tradculture.entity.order;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 商品评价，关联已完成订单明细
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_review")
public class ProductReview extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long orderItemId;

    private Long userId;

    private Long productId;

    private Integer rating;

    private String content;

    private Integer status;
}