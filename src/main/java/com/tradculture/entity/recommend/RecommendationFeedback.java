package com.tradculture.entity.recommend;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 推荐反馈，与曝光记录关联
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recommendation_feedback")
public class RecommendationFeedback extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long impressionId;

    /**
     * 点击/不感兴趣/收藏/加购/购买等
     */
    private Integer feedbackType;

    private Long orderId;
}