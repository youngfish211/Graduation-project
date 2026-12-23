package com.tradculture.service.recommend.impl;

import com.tradculture.dao.recommend.RecommendationFeedbackDao;
import com.tradculture.entity.recommend.RecommendationFeedback;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recommend.RecommendationFeedbackService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 推荐反馈，与曝光记录关联 业务服务实现。
 */
@Service
public class RecommendationFeedbackServiceImpl extends BaseServiceImpl<RecommendationFeedbackDao, RecommendationFeedback> implements RecommendationFeedbackService {

    @Override
    public List<RecommendationFeedback> listByImpressionId(Long impressionId) {
        return baseDao.listByImpressionId(impressionId);
    }

    @Override
    public List<RecommendationFeedback> listByOrderId(Long orderId) {
        return baseDao.listByOrderId(orderId);
    }
}