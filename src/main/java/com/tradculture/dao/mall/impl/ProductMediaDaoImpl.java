package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.ProductMediaDao;
import com.tradculture.entity.mall.ProductMedia;
import com.tradculture.mapper.mall.ProductMediaMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 商品主图、详情图和视频 数据访问实现。
 */
@Repository
public class ProductMediaDaoImpl extends BaseDaoImpl<ProductMediaMapper, ProductMedia> implements ProductMediaDao {

    /**
     * 根据 product_id 查询列表。
     */
    @Override
    public List<ProductMedia> listByProductId(Long productId) {
        return list(new LambdaQueryWrapper<ProductMedia>()
                            .eq(ProductMedia::getProductId, productId));
    }

    /**
     * 根据 sku_id 查询列表。
     */
    @Override
    public List<ProductMedia> listBySkuId(Long skuId) {
        return list(new LambdaQueryWrapper<ProductMedia>()
                            .eq(ProductMedia::getSkuId, skuId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @Override
    public List<ProductMedia> listByFileId(Long fileId) {
        return list(new LambdaQueryWrapper<ProductMedia>()
                            .eq(ProductMedia::getFileId, fileId));
    }
}