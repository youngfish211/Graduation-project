package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.OrderItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单商品快照，商品删除或改价后仍可还原成交内容 Mapper（IO接口）。
 */
@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {
}
