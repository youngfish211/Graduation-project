package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.ProductTagRelationDao;
import com.tradculture.entity.mall.ProductTagRelation;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.ProductTagRelationService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 商品与标签多对多 业务服务实现。
 */
@Service
public class ProductTagRelationServiceImpl extends BaseServiceImpl<ProductTagRelationDao, ProductTagRelation> implements ProductTagRelationService {

    @Override
    public List<ProductTagRelation> listByProductId(Long productId) {
        return baseDao.listByProductId(productId);
    }

    @Override
    public List<ProductTagRelation> listByTagId(Long tagId) {
        return baseDao.listByTagId(tagId);
    }
}