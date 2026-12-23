package com.tradculture.dao.recommend.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recommend.ItemFeatureDao;
import com.tradculture.entity.recommend.ItemFeature;
import com.tradculture.mapper.recommend.ItemFeatureMapper;
import org.springframework.stereotype.Repository;

/**
 * 商品/文化内容特征标签，多态关联 数据访问实现。
 */
@Repository
public class ItemFeatureDaoImpl extends BaseDaoImpl<ItemFeatureMapper, ItemFeature> implements ItemFeatureDao {
}