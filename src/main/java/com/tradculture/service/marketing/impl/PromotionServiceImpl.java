package com.tradculture.service.marketing.impl;

import com.tradculture.dao.marketing.PromotionDao;
import com.tradculture.entity.marketing.Promotion;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.marketing.PromotionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 限时折扣、满减等活动规则 业务服务实现。
 */
@Service
public class PromotionServiceImpl extends BaseServiceImpl<PromotionDao, Promotion> implements PromotionService {

    @Override
    public List<Promotion> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}