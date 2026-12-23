package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.ShoppingOrder;
import java.util.List;

/**
 * 订单主表，地址和金额为下单快照 数据访问接口。
 */
public interface ShoppingOrderDao extends BaseDao<ShoppingOrder> {

    /**
     * 根据 user_id 查询列表。
     */
    List<ShoppingOrder> listByUserId(Long userId);

    /**
     * 根据 order_no 查询单条记录。
     */
    ShoppingOrder getByOrderNo(String orderNo);
}