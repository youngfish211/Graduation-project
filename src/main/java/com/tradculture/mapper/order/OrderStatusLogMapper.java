package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.OrderStatusLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单状态变化日志 Mapper（IO接口）。
 */
@Mapper
public interface OrderStatusLogMapper extends BaseMapper<OrderStatusLog> {
}
