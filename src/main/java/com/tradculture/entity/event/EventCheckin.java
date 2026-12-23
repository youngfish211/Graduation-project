package com.tradculture.entity.event;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 签到记录，二维码应使用一次性或限时凭证
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("event_checkin")
public class EventCheckin extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long registrationId;

    private String checkinCode;

    private LocalDateTime checkedInAt;

    private Long operatorId;
}