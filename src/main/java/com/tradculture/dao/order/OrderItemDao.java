package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.OrderItem;
import java.util.List;

/**
 * 订单商品快照，商品删除或改价后仍可还原成交内容 数据访问接口。
 */
public interface OrderItemDao extends BaseDao<OrderItem> {

    /**
     * 根据 order_id 查询列表。
     */
    List<OrderItem> listByOrderId(Long orderId);
}