package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.Shipment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物流主记录，支持一订单多物流单 Mapper（IO接口）。
 */
@Mapper
public interface ShipmentMapper extends BaseMapper<Shipment> {
}
