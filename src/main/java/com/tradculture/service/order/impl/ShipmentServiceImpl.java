package com.tradculture.service.order.impl;

import com.tradculture.dao.order.ShipmentDao;
import com.tradculture.entity.order.Shipment;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.ShipmentService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 物流主记录，支持一订单多物流单 业务服务实现。
 */
@Service
public class ShipmentServiceImpl extends BaseServiceImpl<ShipmentDao, Shipment> implements ShipmentService {

    @Override
    public List<Shipment> listByOrderId(Long orderId) {
        return baseDao.listByOrderId(orderId);
    }

    @Override
    public List<Shipment> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}