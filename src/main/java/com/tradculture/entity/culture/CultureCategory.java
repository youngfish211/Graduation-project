package com.tradculture.entity.culture;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 文化树形分类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("culture_category")
public class CultureCategory extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long parentId;

    private String name;

    private String code;

    private Integer sortNo;

    private Integer status;
}