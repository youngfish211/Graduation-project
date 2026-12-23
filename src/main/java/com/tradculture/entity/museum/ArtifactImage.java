package com.tradculture.entity.museum;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文物主图/局部图/细节图
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("artifact_image")
public class ArtifactImage extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long artifactId;

    private Long fileId;

    private String viewAngle;

    private Integer isPrimary;

    private String rightsNote;

    private String sourceUrl;
}