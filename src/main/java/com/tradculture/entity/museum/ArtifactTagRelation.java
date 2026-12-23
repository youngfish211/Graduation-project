package com.tradculture.entity.museum;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文物与标签多对多
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("artifact_tag_relation")
public class ArtifactTagRelation extends BaseEntity {
    @TableId
    private Long artifactId;

    @TableField
    private Long tagId;
}