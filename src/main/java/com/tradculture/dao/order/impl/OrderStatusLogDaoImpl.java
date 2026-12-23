package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.OrderStatusLogDao;
import com.tradculture.entity.order.OrderStatusLog;
import com.tradculture.mapper.order.OrderStatusLogMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 订单状态变化日志 数据访问实现。
 */
@Repository
public class OrderStatusLogDaoImpl extends BaseDaoImpl<OrderStatusLogMapper, OrderStatusLog> implements OrderStatusLogDao {

    /**
     * 根据 order_id 查询列表。
     */
    @Override
    public List<OrderStatusLog> listByOrderId(Long orderId) {
        return list(new LambdaQueryWrapper<OrderStatusLog>()
                            .eq(OrderStatusLog::getOrderId, orderId));
    }

    /**
     * 根据 operator_id 查询列表。
     */
    @Override
    public List<OrderStatusLog> listByOperatorId(Long operatorId) {
        return list(new LambdaQueryWrapper<OrderStatusLog>()
                            .eq(OrderStatusLog::getOperatorId, operatorId));
    }
}