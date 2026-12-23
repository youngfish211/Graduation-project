package com.tradculture.entity.marketing;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 积分账户余额
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("points_account")
public class PointsAccount extends BaseEntity {
    @TableId
    private Long userId;

    private Long balance;
}