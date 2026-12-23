package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.OrderItemDao;
import com.tradculture.entity.order.OrderItem;
import com.tradculture.mapper.order.OrderItemMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 订单商品快照，商品删除或改价后仍可还原成交内容 数据访问实现。
 */
@Repository
public class OrderItemDaoImpl extends BaseDaoImpl<OrderItemMapper, OrderItem> implements OrderItemDao {

    /**
     * 根据 order_id 查询列表。
     */
    @Override
    public List<OrderItem> listByOrderId(Long orderId) {
        return list(new LambdaQueryWrapper<OrderItem>()
                            .eq(OrderItem::getOrderId, orderId));
    }
}