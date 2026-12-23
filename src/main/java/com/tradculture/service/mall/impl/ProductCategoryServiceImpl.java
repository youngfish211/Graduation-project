package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.ProductCategoryDao;
import com.tradculture.entity.mall.ProductCategory;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.ProductCategoryService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 商品多级分类 业务服务实现。
 */
@Service
public class ProductCategoryServiceImpl extends BaseServiceImpl<ProductCategoryDao, ProductCategory> implements ProductCategoryService {

    @Override
    public List<ProductCategory> listByParentId(Long parentId) {
        return baseDao.listByParentId(parentId);
    }

    @Override
    public List<ProductCategory> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}