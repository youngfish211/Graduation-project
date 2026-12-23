package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 商品多级分类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_category")
public class ProductCategory extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long parentId;

    private String name;

    private Integer sortNo;

    private Integer status;
}