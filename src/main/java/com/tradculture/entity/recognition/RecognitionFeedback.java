package com.tradculture.entity.recognition;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 识别反馈，人工审核后才可作为训练数据
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recognition_feedback")
public class RecognitionFeedback extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long taskId;

    private Long candidateId;

    private Long userId;

    /**
     * 正确/错误/无法判断
     */
    private Integer feedbackType;

    private String comment;

    private Integer reviewStatus;

    private Long reviewedBy;
}