package com.tradculture.entity.marketing;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 积分变动流水，余额可由流水核对
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("points_log")
public class PointsLog extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long changeAmount;

    private String businessType;

    private Long businessId;

    private Long balanceAfter;
}