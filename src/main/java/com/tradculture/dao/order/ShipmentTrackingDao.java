package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.ShipmentTracking;
import java.util.List;

/**
 * 物流轨迹明细 数据访问接口。
 */
public interface ShipmentTrackingDao extends BaseDao<ShipmentTracking> {

    /**
     * 根据 shipment_id 查询列表。
     */
    List<ShipmentTracking> listByShipmentId(Long shipmentId);
}