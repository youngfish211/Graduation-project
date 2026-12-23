package com.tradculture.service.order;

import com.tradculture.entity.order.OrderItem;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 订单商品快照，商品删除或改价后仍可还原成交内容 业务服务接口。
 */
public interface OrderItemService extends BaseService<OrderItem> {

    /**
     * 根据 order_id 查询列表。
     */
    List<OrderItem> listByOrderId(Long orderId);
}