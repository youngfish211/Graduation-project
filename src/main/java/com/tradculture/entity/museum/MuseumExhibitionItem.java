package com.tradculture.entity.museum;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 展览与文物关联
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("museum_exhibition_item")
public class MuseumExhibitionItem extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long exhibitionId;

    private Long artifactId;

    private Integer sortNo;

    private String sectionTitle;
}