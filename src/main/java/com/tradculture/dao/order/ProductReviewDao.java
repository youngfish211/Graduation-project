package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.ProductReview;
import java.util.List;

/**
 * 商品评价，关联已完成订单明细 数据访问接口。
 */
public interface ProductReviewDao extends BaseDao<ProductReview> {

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