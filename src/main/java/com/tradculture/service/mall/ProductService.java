package com.tradculture.service.mall;

import com.tradculture.entity.mall.Product;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 商品SPU主体 业务服务接口。
 */
public interface ProductService extends BaseService<Product> {

    /**
     * 根据 merchant_id 查询列表。
     */
    List<Product> listByMerchantId(Long merchantId);

    /**
     * 根据 category_id 查询列表。
     */
    List<Product> listByCategoryId(Long categoryId);

    /**
     * 根据 origin_project_id 查询列表。
     */
    List<Product> listByOriginProjectId(Long originProjectId);

    /**
     * 根据状态查询列表。
     */
    List<Product> listByStatus(Integer status);
}