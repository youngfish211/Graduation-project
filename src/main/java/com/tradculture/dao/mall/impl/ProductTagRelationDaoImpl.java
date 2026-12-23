package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.ProductTagRelationDao;
import com.tradculture.entity.mall.ProductTagRelation;
import com.tradculture.mapper.mall.ProductTagRelationMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 商品与标签多对多 数据访问实现。
 */
@Repository
public class ProductTagRelationDaoImpl extends BaseDaoImpl<ProductTagRelationMapper, ProductTagRelation> implements ProductTagRelationDao {

    /**
     * 根据 product_id 查询列表。
     */
    @Override
    public List<ProductTagRelation> listByProductId(Long productId) {
        return list(new LambdaQueryWrapper<ProductTagRelation>()
                            .eq(ProductTagRelation::getProductId, productId));
    }

    /**
     * 根据 tag_id 查询列表。
     */
    @Override
    public List<ProductTagRelation> listByTagId(Long tagId) {
        return list(new LambdaQueryWrapper<ProductTagRelation>()
                            .eq(ProductTagRelation::getTagId, tagId));
    }
}