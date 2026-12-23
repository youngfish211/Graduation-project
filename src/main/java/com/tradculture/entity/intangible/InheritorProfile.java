package com.tradculture.entity.intangible;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 传承人公开资料
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("inheritor_profile")
public class InheritorProfile extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 可关联平台账号，也可仅公开人物资料
     */
    private Long userId;

    private String name;

    private String intro;

    private String specialty;

    private String credentialDesc;

    private Integer verificationStatus;
}