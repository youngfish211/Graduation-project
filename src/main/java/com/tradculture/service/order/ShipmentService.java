package com.tradculture.service.order;

import com.tradculture.entity.order.Shipment;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 物流主记录，支持一订单多物流单 业务服务接口。
 */
public interface ShipmentService extends BaseService<Shipment> {

    /**
     * 根据 order_id 查询列表。
     */
    List<Shipment> listByOrderId(Long orderId);

    /**
     * 根据状态查询列表。
     */
    List<Shipment> listByStatus(Integer status);
}