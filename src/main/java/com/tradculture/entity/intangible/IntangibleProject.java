package com.tradculture.entity.intangible;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 非遗项目主体信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("intangible_project")
public class IntangibleProject extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Long categoryId;

    /**
     * 非遗级别
     */
    private String level;

    private Long regionId;

    private String history;

    private String processDesc;

    private String valueDesc;

    private String protectionStatus;

    private Long coverFileId;

    private Integer status;
}