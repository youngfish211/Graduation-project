package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.Product;
import java.util.List;

/**
 * 商品SPU主体 数据访问接口。
 */
public interface ProductDao extends BaseDao<Product> {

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