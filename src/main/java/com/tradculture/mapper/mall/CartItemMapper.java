package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.CartItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 购物车SKU条目，加入购物车不锁定库存 Mapper（IO接口）。
 */
@Mapper
public interface CartItemMapper extends BaseMapper<CartItem> {
}
