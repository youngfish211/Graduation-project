package com.tradculture.entity.community;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 举报及处理记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("content_report")
public class ContentReport extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long reporterId;

    private String targetType;

    private Long targetId;

    private Integer reasonType;

    private String description;

    private Integer status;

    private Long handlerId;

    private LocalDateTime handledAt;
}