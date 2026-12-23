package com.tradculture.service.mall;

import com.tradculture.entity.mall.ProductTagRelation;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 商品与标签多对多 业务服务接口。
 */
public interface ProductTagRelationService extends BaseService<ProductTagRelation> {

    /**
     * 根据 product_id 查询列表。
     */
    List<ProductTagRelation> listByProductId(Long productId);

    /**
     * 根据 tag_id 查询列表。
     */
    List<ProductTagRelation> listByTagId(Long tagId);
}