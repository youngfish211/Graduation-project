package com.tradculture.entity.expert;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 专家申请证明材料
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("expert_application_file")
public class ExpertApplicationFile extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long applicationId;

    private Long fileId;

    private String fileType;
}