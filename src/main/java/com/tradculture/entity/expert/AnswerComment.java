package com.tradculture.entity.expert;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 回答下的评论/回复
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("answer_comment")
public class AnswerComment extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long answerId;

    private Long userId;

    private Long parentId;

    private String content;

    private Integer status;
}