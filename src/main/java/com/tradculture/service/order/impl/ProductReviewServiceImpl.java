package com.tradculture.service.order.impl;

import com.tradculture.dao.order.ProductReviewDao;
import com.tradculture.entity.order.ProductReview;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.ProductReviewService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 商品评价，关联已完成订单明细 业务服务实现。
 */
@Service
public class ProductReviewServiceImpl extends BaseServiceImpl<ProductReviewDao, ProductReview> implements ProductReviewService {

    @Override
    public List<ProductReview> listByOrderItemId(Long orderItemId) {
        return baseDao.listByOrderItemId(orderItemId);
    }

    @Override
    public List<ProductReview> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<ProductReview> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}