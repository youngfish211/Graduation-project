package com.tradculture.mapper.museum;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.museum.ArtifactTagRelation;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文物与标签多对多 Mapper（IO接口）。
 */
@Mapper
public interface ArtifactTagRelationMapper extends BaseMapper<ArtifactTagRelation> {
}
