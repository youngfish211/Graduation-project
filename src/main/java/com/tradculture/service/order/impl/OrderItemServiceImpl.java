package com.tradculture.service.order.impl;

import com.tradculture.dao.order.OrderItemDao;
import com.tradculture.entity.order.OrderItem;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.OrderItemService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 订单商品快照，商品删除或改价后仍可还原成交内容 业务服务实现。
 */
@Service
public class OrderItemServiceImpl extends BaseServiceImpl<OrderItemDao, OrderItem> implements OrderItemService {

    @Override
    public List<OrderItem> listByOrderId(Long orderId) {
        return baseDao.listByOrderId(orderId);
    }
}