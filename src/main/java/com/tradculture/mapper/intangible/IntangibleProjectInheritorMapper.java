package com.tradculture.mapper.intangible;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.intangible.IntangibleProjectInheritor;
import org.apache.ibatis.annotations.Mapper;

/**
 * 非遗项目与传承人多对多 Mapper（IO接口）。
 */
@Mapper
public interface IntangibleProjectInheritorMapper extends BaseMapper<IntangibleProjectInheritor> {
}
