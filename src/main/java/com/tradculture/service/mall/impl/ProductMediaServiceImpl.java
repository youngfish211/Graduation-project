package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.ProductMediaDao;
import com.tradculture.entity.mall.ProductMedia;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.ProductMediaService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 商品主图、详情图和视频 业务服务实现。
 */
@Service
public class ProductMediaServiceImpl extends BaseServiceImpl<ProductMediaDao, ProductMedia> implements ProductMediaService {

    @Override
    public List<ProductMedia> listByProductId(Long productId) {
        return baseDao.listByProductId(productId);
    }

    @Override
    public List<ProductMedia> listBySkuId(Long skuId) {
        return baseDao.listBySkuId(skuId);
    }

    @Override
    public List<ProductMedia> listByFileId(Long fileId) {
        return baseDao.listByFileId(fileId);
    }
}