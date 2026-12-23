package com.tradculture.entity.intangible;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 非遗项目与传承人多对多
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("intangible_project_inheritor")
public class IntangibleProjectInheritor extends BaseEntity {
    @TableId
    private Long projectId;

    @TableField
    private Long inheritorId;

    /**
     * 代表性传承人/参与者等
     */
    private String relationType;
}