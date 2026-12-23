package com.tradculture.entity.order;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 物流主记录，支持一订单多物流单
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("shipment")
public class Shipment extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long orderId;

    private String carrier;

    private String trackingNo;

    private Integer status;

    private LocalDateTime shippedAt;

    private LocalDateTime receivedAt;
}