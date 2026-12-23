package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.ShipmentTracking;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物流轨迹明细 Mapper（IO接口）。
 */
@Mapper
public interface ShipmentTrackingMapper extends BaseMapper<ShipmentTracking> {
}
