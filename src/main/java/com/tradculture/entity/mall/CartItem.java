package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 购物车SKU条目，加入购物车不锁定库存
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("cart_item")
public class CartItem extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long cartId;

    private Long skuId;

    private Integer quantity;

    private Integer selected;
}