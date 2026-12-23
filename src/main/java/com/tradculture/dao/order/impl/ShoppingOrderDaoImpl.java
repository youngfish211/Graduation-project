package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.ShoppingOrderDao;
import com.tradculture.entity.order.ShoppingOrder;
import com.tradculture.mapper.order.ShoppingOrderMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 订单主表，地址和金额为下单快照 数据访问实现。
 */
@Repository
public class ShoppingOrderDaoImpl extends BaseDaoImpl<ShoppingOrderMapper, ShoppingOrder> implements ShoppingOrderDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<ShoppingOrder> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<ShoppingOrder>()
                            .eq(ShoppingOrder::getUserId, userId));
    }

    /**
     * 根据 order_no 查询单条记录。
     */
    @Override
    public ShoppingOrder getByOrderNo(String orderNo) {
        return getOne(new LambdaQueryWrapper<ShoppingOrder>()
                            .eq(ShoppingOrder::getOrderNo, orderNo), false);
    }
}