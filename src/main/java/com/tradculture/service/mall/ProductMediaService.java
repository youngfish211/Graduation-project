package com.tradculture.service.mall;

import com.tradculture.entity.mall.ProductMedia;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 商品主图、详情图和视频 业务服务接口。
 */
public interface ProductMediaService extends BaseService<ProductMedia> {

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