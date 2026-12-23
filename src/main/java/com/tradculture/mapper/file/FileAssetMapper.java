package com.tradculture.mapper.file;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.file.FileAsset;
import org.apache.ibatis.annotations.Mapper;

/**
 * 统一文件元数据，文件本体存对象存储 Mapper（IO接口）。
 */
@Mapper
public interface FileAssetMapper extends BaseMapper<FileAsset> {
}
