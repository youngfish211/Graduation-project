package com.tradculture.entity.message;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 站内消息或订阅消息模板
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("message_template")
public class MessageTemplate extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String templateCode;

    private String messageType;

    private String titleTemplate;

    private String contentTemplate;

    private Integer status;
}