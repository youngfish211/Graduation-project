package com.tradculture.entity.order;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单主表，地址和金额为下单快照
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("shopping_order")
public class ShoppingOrder extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private Long userId;

    private String receiverName;

    private String receiverPhone;

    /**
     * 下单地址快照
     */
    private String fullAddress;

    private BigDecimal totalAmount;

    private BigDecimal discountAmount;

    private BigDecimal freightAmount;

    private BigDecimal payAmount;

    /**
     * 待付款/待发货/待收货/已完成/已取消/售后处理中
     */
    private Integer orderStatus;

    /**
     * 未支付/支付中/已支付/支付失败/已退款/部分退款
     */
    private Integer payStatus;

    private LocalDateTime paidAt;

    private LocalDateTime closedAt;
}