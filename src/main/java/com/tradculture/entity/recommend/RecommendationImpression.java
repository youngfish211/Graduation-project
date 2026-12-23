package com.tradculture.entity.recommend;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 推荐曝光明细
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recommendation_impression")
public class RecommendationImpression extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String requestId;

    private Long userId;

    private String itemType;

    private Long itemId;

    private Long modelVersionId;

    private Integer rankNo;

    private BigDecimal score;

    private String scene;

    private LocalDateTime shownAt;
}