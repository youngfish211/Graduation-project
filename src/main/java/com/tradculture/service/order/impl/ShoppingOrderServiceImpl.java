package com.tradculture.service.order.impl;

import com.tradculture.dao.order.ShoppingOrderDao;
import com.tradculture.entity.order.ShoppingOrder;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.ShoppingOrderService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 订单主表，地址和金额为下单快照 业务服务实现。
 */
@Service
public class ShoppingOrderServiceImpl extends BaseServiceImpl<ShoppingOrderDao, ShoppingOrder> implements ShoppingOrderService {

    @Override
    public List<ShoppingOrder> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public ShoppingOrder getByOrderNo(String orderNo) {
        return baseDao.getByOrderNo(orderNo);
    }
}