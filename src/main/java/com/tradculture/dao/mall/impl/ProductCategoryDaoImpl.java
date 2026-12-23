package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.ProductCategoryDao;
import com.tradculture.entity.mall.ProductCategory;
import com.tradculture.mapper.mall.ProductCategoryMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 商品多级分类 数据访问实现。
 */
@Repository
public class ProductCategoryDaoImpl extends BaseDaoImpl<ProductCategoryMapper, ProductCategory> implements ProductCategoryDao {

    /**
     * 根据 parent_id 查询列表。
     */
    @Override
    public List<ProductCategory> listByParentId(Long parentId) {
        return list(new LambdaQueryWrapper<ProductCategory>()
                            .eq(ProductCategory::getParentId, parentId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<ProductCategory> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<ProductCategory>()
                            .eq(ProductCategory::getStatus, status));
    }
}