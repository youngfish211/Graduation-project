package com.tradculture.entity.marketing;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券规则模板
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("coupon")
public class Coupon extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String couponName;

    /**
     * 金额券/折扣券
     */
    private Integer couponType;

    private BigDecimal thresholdAmount;

    private BigDecimal discountAmount;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private Integer totalCount;

    private Integer perUserLimit;

    private Integer status;
}