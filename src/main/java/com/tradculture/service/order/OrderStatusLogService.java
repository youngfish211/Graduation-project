package com.tradculture.service.order;

import com.tradculture.entity.order.OrderStatusLog;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 订单状态变化日志 业务服务接口。
 */
public interface OrderStatusLogService extends BaseService<OrderStatusLog> {

    /**
     * 根据 order_id 查询列表。
     */
    List<OrderStatusLog> listByOrderId(Long orderId);

    /**
     * 根据 operator_id 查询列表。
     */
    List<OrderStatusLog> listByOperatorId(Long operatorId);
}