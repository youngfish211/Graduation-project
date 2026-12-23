package com.tradculture.entity.recognition;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 识别模型版本登记
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recognition_model_version")
public class RecognitionModelVersion extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String modelCode;

    private String version;

    private String modelPath;

    private String description;

    private Integer status;

    private LocalDateTime releasedAt;
}