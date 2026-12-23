package com.tradculture.entity.recommend;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;

/**
 * 商品/文化内容特征标签，多态关联
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("item_feature")
public class ItemFeature extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 商品/文化内容等
     */
    private String itemType;

    private Long itemId;

    private String featureKey;

    private String featureValue;

    private BigDecimal weight;
}