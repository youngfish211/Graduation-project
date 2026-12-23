package com.tradculture.service.order;

import com.tradculture.entity.order.ProductReview;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 商品评价，关联已完成订单明细 业务服务接口。
 */
public interface ProductReviewService extends BaseService<ProductReview> {

    /**
     * 根据 order_item_id 查询列表。
     */
    List<ProductReview> listByOrderItemId(Long orderItemId);

    /**
     * 根据 user_id 查询列表。
     */
    List<ProductReview> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<ProductReview> listByStatus(Integer status);
}