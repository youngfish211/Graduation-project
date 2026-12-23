package com.tradculture.entity.recommend;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 推荐算法版本、参数和上线记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("recommendation_model")
public class RecommendationModel extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String modelName;

    private String modelVersion;

    private String algorithmType;

    private String parametersJson;

    private Integer status;

    private LocalDateTime publishedAt;
}