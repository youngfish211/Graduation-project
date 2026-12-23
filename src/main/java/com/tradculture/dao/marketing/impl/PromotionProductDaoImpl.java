package com.tradculture.dao.marketing.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.marketing.PromotionProductDao;
import com.tradculture.entity.marketing.PromotionProduct;
import com.tradculture.mapper.marketing.PromotionProductMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 活动适用商品 数据访问实现。
 */
@Repository
public class PromotionProductDaoImpl extends BaseDaoImpl<PromotionProductMapper, PromotionProduct> implements PromotionProductDao {

    /**
     * 根据 promotion_id 查询列表。
     */
    @Override
    public List<PromotionProduct> listByPromotionId(Long promotionId) {
        return list(new LambdaQueryWrapper<PromotionProduct>()
                            .eq(PromotionProduct::getPromotionId, promotionId));
    }

    /**
     * 根据 product_id 查询列表。
     */
    @Override
    public List<PromotionProduct> listByProductId(Long productId) {
        return list(new LambdaQueryWrapper<PromotionProduct>()
                            .eq(PromotionProduct::getProductId, productId));
    }
}