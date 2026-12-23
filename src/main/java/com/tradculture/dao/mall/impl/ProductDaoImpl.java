package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.ProductDao;
import com.tradculture.entity.mall.Product;
import com.tradculture.mapper.mall.ProductMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 商品SPU主体 数据访问实现。
 */
@Repository
public class ProductDaoImpl extends BaseDaoImpl<ProductMapper, Product> implements ProductDao {

    /**
     * 根据 merchant_id 查询列表。
     */
    @Override
    public List<Product> listByMerchantId(Long merchantId) {
        return list(new LambdaQueryWrapper<Product>()
                            .eq(Product::getMerchantId, merchantId));
    }

    /**
     * 根据 category_id 查询列表。
     */
    @Override
    public List<Product> listByCategoryId(Long categoryId) {
        return list(new LambdaQueryWrapper<Product>()
                            .eq(Product::getCategoryId, categoryId));
    }

    /**
     * 根据 origin_project_id 查询列表。
     */
    @Override
    public List<Product> listByOriginProjectId(Long originProjectId) {
        return list(new LambdaQueryWrapper<Product>()
                            .eq(Product::getOriginProjectId, originProjectId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Product> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Product>()
                            .eq(Product::getStatus, status));
    }
}