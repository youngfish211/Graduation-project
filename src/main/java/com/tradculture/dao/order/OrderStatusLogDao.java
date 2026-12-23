package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.OrderStatusLog;
import java.util.List;

/**
 * 订单状态变化日志 数据访问接口。
 */
public interface OrderStatusLogDao extends BaseDao<OrderStatusLog> {

    /**
     * 根据 order_id 查询列表。
     */
    List<OrderStatusLog> listByOrderId(Long orderId);

    /**
     * 根据 operator_id 查询列表。
     */
    List<OrderStatusLog> listByOperatorId(Long operatorId);
}