package com.tradculture.entity.culture;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 文化目录内容主表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("culture_resource")
public class CultureResource extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long categoryId;

    private String title;

    private String summary;

    private String content;

    private Long regionId;

    private String sourceName;

    private String sourceUrl;

    /**
     * DRAFT/PENDING/PUBLISHED/REJECTED/OFFLINE
     */
    private Integer status;

    private LocalDateTime publishedAt;

    @TableLogic
    private LocalDateTime deletedAt;
}