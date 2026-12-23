package com.tradculture.entity.culture;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文化资源与标签多对多
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("culture_resource_tag")
public class CultureResourceTag extends BaseEntity {
    @TableId
    private Long resourceId;

    @TableField
    private Long tagId;
}