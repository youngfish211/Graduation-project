package com.tradculture.entity.user;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDate;

/**
 * 个人资料扩展表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("user_profile")
public class UserProfile extends BaseEntity {
    /**
     * 用户ID，与sys_user一对一
     */
    @TableId
    private Long userId;

    private String nickname;

    private Long avatarFileId;

    private Integer gender;

    private LocalDate birthday;

    private String bio;

    private Long regionId;
}