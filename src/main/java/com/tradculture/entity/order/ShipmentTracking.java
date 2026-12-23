package com.tradculture.entity.order;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 物流轨迹明细
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("shipment_tracking")
public class ShipmentTracking extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long shipmentId;

    private String trackingStatus;

    private String trackingDesc;

    private LocalDateTime occurredAt;
}