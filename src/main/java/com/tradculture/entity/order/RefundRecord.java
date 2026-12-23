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
 * 退款申请和退款结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("refund_record")
public class RefundRecord extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long orderId;

    private Long paymentId;

    private String refundNo;

    private BigDecimal amount;

    private String reason;

    private Integer status;

    private Long reviewerId;

    private LocalDateTime refundedAt;
}