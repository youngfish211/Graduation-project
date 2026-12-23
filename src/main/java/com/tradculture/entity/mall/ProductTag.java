package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 传统工艺/节日主题/文化地域标签
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_tag")
public class ProductTag extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String tagName;

    private String tagType;
}