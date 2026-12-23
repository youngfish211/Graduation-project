package com.tradculture.entity.marketing;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 用户领取优惠券实例
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("user_coupon")
public class UserCoupon extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long couponId;

    private Long userId;

    private Integer couponStatus;

    private LocalDateTime receivedAt;

    private Long usedOrderId;

    private LocalDateTime usedAt;
}