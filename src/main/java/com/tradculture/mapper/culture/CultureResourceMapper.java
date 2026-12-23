package com.tradculture.mapper.culture;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.culture.CultureResource;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文化目录内容主表 Mapper（IO接口）。
 */
@Mapper
public interface CultureResourceMapper extends BaseMapper<CultureResource> {
}
