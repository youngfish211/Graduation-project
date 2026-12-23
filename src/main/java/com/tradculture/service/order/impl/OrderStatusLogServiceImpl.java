package com.tradculture.service.order.impl;

import com.tradculture.dao.order.OrderStatusLogDao;
import com.tradculture.entity.order.OrderStatusLog;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.OrderStatusLogService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 订单状态变化日志 业务服务实现。
 */
@Service
public class OrderStatusLogServiceImpl extends BaseServiceImpl<OrderStatusLogDao, OrderStatusLog> implements OrderStatusLogService {

    @Override
    public List<OrderStatusLog> listByOrderId(Long orderId) {
        return baseDao.listByOrderId(orderId);
    }

    @Override
    public List<OrderStatusLog> listByOperatorId(Long operatorId) {
        return baseDao.listByOperatorId(operatorId);
    }
}