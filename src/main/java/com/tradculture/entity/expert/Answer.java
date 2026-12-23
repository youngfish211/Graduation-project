package com.tradculture.entity.expert;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 问题回答
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("answer")
public class Answer extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long questionId;

    private Long userId;

    private String content;

    /**
     * 应由服务端认证状态判定
     */
    private Integer isExpertAnswer;

    private Integer likeCount;

    private Integer status;

    @TableLogic
    private LocalDateTime deletedAt;
}