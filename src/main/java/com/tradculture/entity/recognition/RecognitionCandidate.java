package com.tradculture.entity.recognition;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;

/**
 * 识别任务候选文物结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recognition_candidate")
public class RecognitionCandidate extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long taskId;

    private Long artifactId;

    private Integer rankNo;

    /**
     * 模型相似度，不等同真伪概率
     */
    private BigDecimal similarityScore;

    private Integer confidenceLevel;

    private String matchedFeatures;
}