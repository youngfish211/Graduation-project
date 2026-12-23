package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.ProductTagRelation;
import java.util.List;

/**
 * 商品与标签多对多 数据访问接口。
 */
public interface ProductTagRelationDao extends BaseDao<ProductTagRelation> {

    /**
     * 根据 product_id 查询列表。
     */
    List<ProductTagRelation> listByProductId(Long productId);

    /**
     * 根据 tag_id 查询列表。
     */
    List<ProductTagRelation> listByTagId(Long tagId);
}