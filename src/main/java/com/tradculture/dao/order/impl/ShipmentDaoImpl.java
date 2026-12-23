package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.ShipmentDao;
import com.tradculture.entity.order.Shipment;
import com.tradculture.mapper.order.ShipmentMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 物流主记录，支持一订单多物流单 数据访问实现。
 */
@Repository
public class ShipmentDaoImpl extends BaseDaoImpl<ShipmentMapper, Shipment> implements ShipmentDao {

    /**
     * 根据 order_id 查询列表。
     */
    @Override
    public List<Shipment> listByOrderId(Long orderId) {
        return list(new LambdaQueryWrapper<Shipment>()
                            .eq(Shipment::getOrderId, orderId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Shipment> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Shipment>()
                            .eq(Shipment::getStatus, status));
    }
}