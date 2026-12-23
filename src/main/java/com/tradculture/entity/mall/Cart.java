package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 用户购物车主表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("cart")
public class Cart extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;
}