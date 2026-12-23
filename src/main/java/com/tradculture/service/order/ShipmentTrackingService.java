package com.tradculture.service.order;

import com.tradculture.entity.order.ShipmentTracking;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 物流轨迹明细 业务服务接口。
 */
public interface ShipmentTrackingService extends BaseService<ShipmentTracking> {

    /**
     * 根据 shipment_id 查询列表。
     */
    List<ShipmentTracking> listByShipmentId(Long shipmentId);
}