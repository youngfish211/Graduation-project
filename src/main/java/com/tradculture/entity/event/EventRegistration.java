package com.tradculture.entity.event;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 活动报名记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("event_registration")
public class EventRegistration extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long eventId;

    private Long userId;

    private String contactName;

    private String contactPhone;

    private Integer status;

    private LocalDateTime registeredAt;
}