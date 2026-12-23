package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 商品主图、详情图和视频
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_media")
public class ProductMedia extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long productId;

    private Long skuId;

    private Long fileId;

    private Integer mediaType;

    private Integer sortNo;
}