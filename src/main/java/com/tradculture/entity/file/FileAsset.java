package com.tradculture.entity.file;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;

/**
 * 统一文件元数据，文件本体存对象存储
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("file_asset")
public class FileAsset extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 上传者/拥有者
     */
    private Long ownerUserId;

    /**
     * 对象存储Key
     */
    private String storageKey;

    /**
     * 原始文件名
     */
    private String originalName;

    /**
     * MIME类型
     */
    private String contentType;

    /**
     * 文件大小
     */
    private Long sizeBytes;

    /**
     * 文件校验值
     */
    private String checksum;

    /**
     * 公开/私有/受控
     */
    private Integer visibility;

    private Integer status;
}