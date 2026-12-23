package com.tradculture.service.recommend;

import com.tradculture.entity.recommend.RecommendationFeedback;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 推荐反馈，与曝光记录关联 业务服务接口。
 */
public interface RecommendationFeedbackService extends BaseService<RecommendationFeedback> {

    /**
     * 根据 impression_id 查询列表。
     */
    List<RecommendationFeedback> listByImpressionId(Long impressionId);

    /**
     * 根据 order_id 查询列表。
     */
    List<RecommendationFeedback> listByOrderId(Long orderId);
}