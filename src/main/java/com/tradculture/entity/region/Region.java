package com.tradculture.entity.region;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 省市区县或平台自定义区域
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("region")
public class Region extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long parentId;

    /**
     * 行政区划或平台区域编码
     */
    private String regionCode;

    private String regionName;

    /**
     * 层级
     */
    private Integer level;
}