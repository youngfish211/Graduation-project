package com.tradculture.entity.expert;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 专家申请记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("expert_application")
public class ExpertApplication extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String realName;

    private String phone;

    private String email;

    /**
     * 领域ID，可按业务字典扩展
     */
    private Long fieldId;

    private String expertiseDesc;

    private Integer status;

    private String reviewComment;

    private Long reviewerId;

    private LocalDateTime reviewedAt;
}