package com.tradculture.entity.expert;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 认证通过后的专家公开档案
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("expert_profile")
public class ExpertProfile extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String displayName;

    private String organization;

    private String title;

    private String bio;

    private LocalDateTime verifiedAt;
}