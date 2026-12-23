package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 商品SPU主体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product")
public class Product extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long merchantId;

    private Long categoryId;

    private String name;

    private String subtitle;

    private String description;

    private String culturalStory;

    /**
     * 关联非遗项目
     */
    private Long originProjectId;

    private Integer status;

    private Integer auditStatus;

    private LocalDateTime publishedAt;

    @TableLogic
    private LocalDateTime deletedAt;
}