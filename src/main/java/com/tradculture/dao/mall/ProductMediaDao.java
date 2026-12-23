package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.ProductMedia;
import java.util.List;

/**
 * 商品主图、详情图和视频 数据访问接口。
 */
public interface ProductMediaDao extends BaseDao<ProductMedia> {

    /**
     * 根据 product_id 查询列表。
     */
    List<ProductMedia> listByProductId(Long productId);

    /**
     * 根据 sku_id 查询列表。
     */
    List<ProductMedia> listBySkuId(Long skuId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ProductMedia> listByFileId(Long fileId);
}