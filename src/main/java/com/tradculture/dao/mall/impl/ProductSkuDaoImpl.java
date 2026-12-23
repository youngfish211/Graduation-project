package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.ProductSkuDao;
import com.tradculture.entity.mall.ProductSku;
import com.tradculture.mapper.mall.ProductSkuMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * SKU规格、价格和库存，可售库存=stock-locked_stock 数据访问实现。
 */
@Repository
public class ProductSkuDaoImpl extends BaseDaoImpl<ProductSkuMapper, ProductSku> implements ProductSkuDao {

    /**
     * 根据 product_id 查询列表。
     */
    @Override
    public List<ProductSku> listByProductId(Long productId) {
        return list(new LambdaQueryWrapper<ProductSku>()
                            .eq(ProductSku::getProductId, productId));
    }

    /**
     * 根据 sku_code 查询单条记录。
     */
    @Override
    public ProductSku getBySkuCode(String skuCode) {
        return getOne(new LambdaQueryWrapper<ProductSku>()
                            .eq(ProductSku::getSkuCode, skuCode), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<ProductSku> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<ProductSku>()
                            .eq(ProductSku::getStatus, status));
    }
}