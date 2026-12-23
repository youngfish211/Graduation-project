package com.tradculture.entity.recommend;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;

/**
 * 用户兴趣权重
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("user_interest")
public class UserInterest extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String interestType;

    private String interestKey;

    private BigDecimal interestScore;

    private String sourceType;
}