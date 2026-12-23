package com.tradculture.service.order;

import com.tradculture.entity.order.ShoppingOrder;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 订单主表，地址和金额为下单快照 业务服务接口。
 */
public interface ShoppingOrderService extends BaseService<ShoppingOrder> {

    /**
     * 根据 user_id 查询列表。
     */
    List<ShoppingOrder> listByUserId(Long userId);

    /**
     * 根据 order_no 查询单条记录。
     */
    ShoppingOrder getByOrderNo(String orderNo);
}