package com.tradculture.entity.message;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 推送尝试、渠道返回状态和失败原因
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("push_delivery_log")
public class PushDeliveryLog extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long messageId;

    private String channel;

    private String providerMessageId;

    private Integer status;

    private String failureReason;

    private LocalDateTime sentAt;
}