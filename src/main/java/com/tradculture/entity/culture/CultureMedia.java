package com.tradculture.entity.culture;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文化条目媒体附件
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("culture_media")
public class CultureMedia extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long resourceId;

    /**
     * 图片/视频/音频
     */
    private Integer mediaType;

    private Long fileId;

    private Integer coverFlag;

    private Integer sortNo;
}