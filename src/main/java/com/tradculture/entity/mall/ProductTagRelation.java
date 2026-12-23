package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 商品与标签多对多
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_tag_relation")
public class ProductTagRelation extends BaseEntity {
    @TableId
    private Long productId;

    @TableField
    private Long tagId;
}