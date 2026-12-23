package com.tradculture.mapper.culture;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.culture.CultureResourceTag;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文化资源与标签多对多 Mapper（IO接口）。
 */
@Mapper
public interface CultureResourceTagMapper extends BaseMapper<CultureResourceTag> {
}
