package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.ProductDao;
import com.tradculture.entity.mall.Product;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.ProductService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 商品SPU主体 业务服务实现。
 */
@Service
public class ProductServiceImpl extends BaseServiceImpl<ProductDao, Product> implements ProductService {

    @Override
    public List<Product> listByMerchantId(Long merchantId) {
        return baseDao.listByMerchantId(merchantId);
    }

    @Override
    public List<Product> listByCategoryId(Long categoryId) {
        return baseDao.listByCategoryId(categoryId);
    }

    @Override
    public List<Product> listByOriginProjectId(Long originProjectId) {
        return baseDao.listByOriginProjectId(originProjectId);
    }

    @Override
    public List<Product> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}