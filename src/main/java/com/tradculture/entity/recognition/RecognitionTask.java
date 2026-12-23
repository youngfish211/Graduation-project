package com.tradculture.entity.recognition;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 图片识别请求任务
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recognition_task")
public class RecognitionTask extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long uploadFileId;

    /**
     * 待处理/处理中/成功/低置信度/失败
     */
    private Integer status;

    private BigDecimal imageQualityScore;

    private Long modelVersionId;

    private String errorCode;

    private LocalDateTime startedAt;

    private LocalDateTime finishedAt;
}