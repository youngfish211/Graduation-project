package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.ProductCategory;
import java.util.List;

/**
 * 商品多级分类 数据访问接口。
 */
public interface ProductCategoryDao extends BaseDao<ProductCategory> {

    /**
     * 根据 parent_id 查询列表。
     */
    List<ProductCategory> listByParentId(Long parentId);

    /**
     * 根据状态查询列表。
     */
    List<ProductCategory> listByStatus(Integer status);
}