package com.tradculture.mapper.museum;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.museum.ArtifactTag;
import org.apache.ibatis.annotations.Mapper;

/**
 * 器型/纹饰/材质/工艺标签 Mapper（IO接口）。
 */
@Mapper
public interface ArtifactTagMapper extends BaseMapper<ArtifactTag> {
}
