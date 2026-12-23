package com.tradculture.dao.marketing;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.marketing.PromotionProduct;
import java.util.List;

/**
 * 活动适用商品 数据访问接口。
 */
public interface PromotionProductDao extends BaseDao<PromotionProduct> {

    /**
     * 根据 promotion_id 查询列表。
     */
    List<PromotionProduct> listByPromotionId(Long promotionId);

    /**
     * 根据 product_id 查询列表。
     */
    List<PromotionProduct> listByProductId(Long productId);
}