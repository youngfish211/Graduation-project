package com.tradculture.mapper.culture;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.culture.CultureCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文化树形分类 Mapper（IO接口）。
 */
@Mapper
public interface CultureCategoryMapper extends BaseMapper<CultureCategory> {
}
