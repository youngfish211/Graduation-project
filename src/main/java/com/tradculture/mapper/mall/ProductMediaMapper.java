package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.ProductMedia;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品主图、详情图和视频 Mapper（IO接口）。
 */
@Mapper
public interface ProductMediaMapper extends BaseMapper<ProductMedia> {
}
