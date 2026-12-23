package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.Cart;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户购物车主表 Mapper（IO接口）。
 */
@Mapper
public interface CartMapper extends BaseMapper<Cart> {
}
