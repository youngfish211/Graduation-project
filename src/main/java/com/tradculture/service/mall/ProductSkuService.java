package com.tradculture.service.mall;

import com.tradculture.entity.mall.ProductSku;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * SKU规格、价格和库存，可售库存=stock-locked_stock 业务服务接口。
 */
public interface ProductSkuService extends BaseService<ProductSku> {

    /**
     * 根据 product_id 查询列表。
     */
    List<ProductSku> listByProductId(Long productId);

    /**
     * 根据 sku_code 查询单条记录。
     */
    ProductSku getBySkuCode(String skuCode);

    /**
     * 根据状态查询列表。
     */
    List<ProductSku> listByStatus(Integer status);
}