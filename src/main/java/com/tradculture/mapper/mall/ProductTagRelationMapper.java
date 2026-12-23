package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.ProductTagRelation;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品与标签多对多 Mapper（IO接口）。
 */
@Mapper
public interface ProductTagRelationMapper extends BaseMapper<ProductTagRelation> {
}
