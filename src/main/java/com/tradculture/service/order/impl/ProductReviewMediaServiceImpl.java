package com.tradculture.service.order.impl;

import com.tradculture.dao.order.ProductReviewMediaDao;
import com.tradculture.entity.order.ProductReviewMedia;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.ProductReviewMediaService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 评价图片附件 业务服务实现。
 */
@Service
public class ProductReviewMediaServiceImpl extends BaseServiceImpl<ProductReviewMediaDao, ProductReviewMedia> implements ProductReviewMediaService {

    @Override
    public List<ProductReviewMedia> listByReviewId(Long reviewId) {
        return baseDao.listByReviewId(reviewId);
    }

    @Override
    public List<ProductReviewMedia> listByFileId(Long fileId) {
        return baseDao.listByFileId(fileId);
    }
}