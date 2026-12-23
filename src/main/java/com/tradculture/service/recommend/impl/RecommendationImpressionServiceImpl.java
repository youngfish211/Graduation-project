package com.tradculture.service.recommend.impl;

import com.tradculture.dao.recommend.RecommendationImpressionDao;
import com.tradculture.entity.recommend.RecommendationImpression;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recommend.RecommendationImpressionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 推荐曝光明细 业务服务实现。
 */
@Service
public class RecommendationImpressionServiceImpl extends BaseServiceImpl<RecommendationImpressionDao, RecommendationImpression> implements RecommendationImpressionService {

    @Override
    public List<RecommendationImpression> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<RecommendationImpression> listByModelVersionId(Long modelVersionId) {
        return baseDao.listByModelVersionId(modelVersionId);
    }
}