package com.tradculture.entity.museum;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 器型/纹饰/材质/工艺标签
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("artifact_tag")
public class ArtifactTag extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String tagName;
}