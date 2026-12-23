package com.tradculture.mapper.museum;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.museum.Artifact;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文物/展品知识主表 Mapper（IO接口）。
 */
@Mapper
public interface ArtifactMapper extends BaseMapper<Artifact> {
}
