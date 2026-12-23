package com.tradculture.service.mall;

import com.tradculture.entity.mall.ProductCategory;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 商品多级分类 业务服务接口。
 */
public interface ProductCategoryService extends BaseService<ProductCategory> {

    /**
     * 根据 parent_id 查询列表。
     */
    List<ProductCategory> listByParentId(Long parentId);

    /**
     * 根据状态查询列表。
     */
    List<ProductCategory> listByStatus(Integer status);
}