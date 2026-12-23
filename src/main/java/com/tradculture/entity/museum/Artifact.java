package com.tradculture.entity.museum;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文物/展品知识主表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("artifact")
public class Artifact extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Long categoryId;

    private String periodName;

    private String dynasty;

    private String material;

    private String sizeDesc;

    private String originPlace;

    private String collectionOrg;

    private String description;

    private String historicalValue;

    private String sourceName;

    private String sourceUrl;

    private Integer verificationStatus;
}