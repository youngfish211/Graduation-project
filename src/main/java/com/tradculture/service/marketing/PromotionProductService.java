package com.tradculture.service.marketing;

import com.tradculture.entity.marketing.PromotionProduct;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 活动适用商品 业务服务接口。
 */
public interface PromotionProductService extends BaseService<PromotionProduct> {

    /**
     * 根据 promotion_id 查询列表。
     */
    List<PromotionProduct> listByPromotionId(Long promotionId);

    /**
     * 根据 product_id 查询列表。
     */
    List<PromotionProduct> listByProductId(Long productId);
}