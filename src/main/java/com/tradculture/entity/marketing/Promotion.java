package com.tradculture.entity.marketing;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 限时折扣、满减等活动规则
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("promotion")
public class Promotion extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Integer promotionType;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private String rulesJson;

    private Integer status;
}