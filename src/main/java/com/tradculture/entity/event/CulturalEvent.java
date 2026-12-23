package com.tradculture.entity.event;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 文化活动信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("cultural_event")
public class CulturalEvent extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String title;

    private Long categoryId;

    private String intro;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private String address;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private Integer capacity;

    private LocalDateTime registrationDeadline;

    private Integer status;
}