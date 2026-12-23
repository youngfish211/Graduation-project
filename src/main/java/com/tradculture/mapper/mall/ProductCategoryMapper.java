package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.ProductCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品多级分类 Mapper（IO接口）。
 */
@Mapper
public interface ProductCategoryMapper extends BaseMapper<ProductCategory> {
}
