package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.Product;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品SPU主体 Mapper（IO接口）。
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}
