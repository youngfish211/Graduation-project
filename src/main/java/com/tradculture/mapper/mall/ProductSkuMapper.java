package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.ProductSku;
import org.apache.ibatis.annotations.Mapper;

/**
 * SKU规格、价格和库存，可售库存=stock-locked_stock Mapper（IO接口）。
 */
@Mapper
public interface ProductSkuMapper extends BaseMapper<ProductSku> {
}
