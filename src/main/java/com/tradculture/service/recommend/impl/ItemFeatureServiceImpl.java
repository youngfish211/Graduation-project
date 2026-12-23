package com.tradculture.service.recommend.impl;

import com.tradculture.dao.recommend.ItemFeatureDao;
import com.tradculture.entity.recommend.ItemFeature;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recommend.ItemFeatureService;
import org.springframework.stereotype.Service;

/**
 * 商品/文化内容特征标签，多态关联 业务服务实现。
 */
@Service
public class ItemFeatureServiceImpl extends BaseServiceImpl<ItemFeatureDao, ItemFeature> implements ItemFeatureService {
}