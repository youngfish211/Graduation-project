package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.ShipmentTrackingDao;
import com.tradculture.entity.order.ShipmentTracking;
import com.tradculture.mapper.order.ShipmentTrackingMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 物流轨迹明细 数据访问实现。
 */
@Repository
public class ShipmentTrackingDaoImpl extends BaseDaoImpl<ShipmentTrackingMapper, ShipmentTracking> implements ShipmentTrackingDao {

    /**
     * 根据 shipment_id 查询列表。
     */
    @Override
    public List<ShipmentTracking> listByShipmentId(Long shipmentId) {
        return list(new LambdaQueryWrapper<ShipmentTracking>()
                            .eq(ShipmentTracking::getShipmentId, shipmentId));
    }
}