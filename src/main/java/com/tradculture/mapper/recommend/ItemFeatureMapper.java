package com.tradculture.mapper.recommend;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recommend.ItemFeature;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品/文化内容特征标签，多态关联 Mapper（IO接口）。
 */
@Mapper
public interface ItemFeatureMapper extends BaseMapper<ItemFeature> {
}
