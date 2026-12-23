package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.Shipment;
import java.util.List;

/**
 * 物流主记录，支持一订单多物流单 数据访问接口。
 */
public interface ShipmentDao extends BaseDao<Shipment> {

    /**
     * 根据 order_id 查询列表。
     */
    List<Shipment> listByOrderId(Long orderId);

    /**
     * 根据状态查询列表。
     */
    List<Shipment> listByStatus(Integer status);
}