package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.ProductTag;
import org.apache.ibatis.annotations.Mapper;

/**
 * 传统工艺/节日主题/文化地域标签 Mapper（IO接口）。
 */
@Mapper
public interface ProductTagMapper extends BaseMapper<ProductTag> {
}
