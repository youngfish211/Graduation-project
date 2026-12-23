package com.tradculture.entity.culture;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;

/**
 * 文化地图点位
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("culture_map_point")
public class CultureMapPoint extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联资源类型
     */
    private String resourceType;

    /**
     * 关联资源ID，多态关联
     */
    private Long resourceId;

    private String name;

    private String address;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private Long regionId;
}