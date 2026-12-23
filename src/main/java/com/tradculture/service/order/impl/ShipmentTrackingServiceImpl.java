package com.tradculture.service.order.impl;

import com.tradculture.dao.order.ShipmentTrackingDao;
import com.tradculture.entity.order.ShipmentTracking;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.ShipmentTrackingService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 物流轨迹明细 业务服务实现。
 */
@Service
public class ShipmentTrackingServiceImpl extends BaseServiceImpl<ShipmentTrackingDao, ShipmentTracking> implements ShipmentTrackingService {

    @Override
    public List<ShipmentTracking> listByShipmentId(Long shipmentId) {
        return baseDao.listByShipmentId(shipmentId);
    }
}