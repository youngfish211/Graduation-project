package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.ShoppingOrder;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单主表，地址和金额为下单快照 Mapper（IO接口）。
 */
@Mapper
public interface ShoppingOrderMapper extends BaseMapper<ShoppingOrder> {
}
