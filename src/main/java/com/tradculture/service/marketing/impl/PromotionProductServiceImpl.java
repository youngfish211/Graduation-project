package com.tradculture.service.marketing.impl;

import com.tradculture.dao.marketing.PromotionProductDao;
import com.tradculture.entity.marketing.PromotionProduct;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.marketing.PromotionProductService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 活动适用商品 业务服务实现。
 */
@Service
public class PromotionProductServiceImpl extends BaseServiceImpl<PromotionProductDao, PromotionProduct> implements PromotionProductService {

    @Override
    public List<PromotionProduct> listByPromotionId(Long promotionId) {
        return baseDao.listByPromotionId(promotionId);
    }

    @Override
    public List<PromotionProduct> listByProductId(Long productId) {
        return baseDao.listByProductId(productId);
    }
}