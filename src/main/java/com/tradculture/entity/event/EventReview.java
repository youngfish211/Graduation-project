package com.tradculture.entity.event;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 活动评价
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("event_review")
public class EventReview extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long eventId;

    private Long userId;

    private Integer rating;

    private String content;
}