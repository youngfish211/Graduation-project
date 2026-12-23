package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.ProductReviewDao;
import com.tradculture.entity.order.ProductReview;
import com.tradculture.mapper.order.ProductReviewMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 商品评价，关联已完成订单明细 数据访问实现。
 */
@Repository
public class ProductReviewDaoImpl extends BaseDaoImpl<ProductReviewMapper, ProductReview> implements ProductReviewDao {

    /**
     * 根据 order_item_id 查询列表。
     */
    @Override
    public List<ProductReview> listByOrderItemId(Long orderItemId) {
        return list(new LambdaQueryWrapper<ProductReview>()
                            .eq(ProductReview::getOrderItemId, orderItemId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<ProductReview> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<ProductReview>()
                            .eq(ProductReview::getUserId, userId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<ProductReview> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<ProductReview>()
                            .eq(ProductReview::getStatus, status));
    }
}