package com.tradculture.entity.order;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 评价图片附件
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_review_media")
public class ProductReviewMedia extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long reviewId;

    private Long fileId;

    private Integer sortNo;
}