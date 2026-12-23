package com.tradculture.mapper.museum;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.museum.ArtifactImage;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文物主图/局部图/细节图 Mapper（IO接口）。
 */
@Mapper
public interface ArtifactImageMapper extends BaseMapper<ArtifactImage> {
}
