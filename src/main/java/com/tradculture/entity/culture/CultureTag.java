package com.tradculture.entity.culture;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文化主题/地域/技艺标签
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("culture_tag")
public class CultureTag extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String tagName;

    private String tagType;
}