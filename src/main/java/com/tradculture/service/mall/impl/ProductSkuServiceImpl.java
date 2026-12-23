package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.ProductSkuDao;
import com.tradculture.entity.mall.ProductSku;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.ProductSkuService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * SKU规格、价格和库存，可售库存=stock-locked_stock 业务服务实现。
 */
@Service
public class ProductSkuServiceImpl extends BaseServiceImpl<ProductSkuDao, ProductSku> implements ProductSkuService {

    @Override
    public List<ProductSku> listByProductId(Long productId) {
        return baseDao.listByProductId(productId);
    }

    @Override
    public ProductSku getBySkuCode(String skuCode) {
        return baseDao.getBySkuCode(skuCode);
    }

    @Override
    public List<ProductSku> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}