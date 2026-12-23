package com.tradculture.dao.recommend;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recommend.RecommendationFeedback;
import java.util.List;

/**
 * 推荐反馈，与曝光记录关联 数据访问接口。
 */
public interface RecommendationFeedbackDao extends BaseDao<RecommendationFeedback> {

    /**
     * 根据 impression_id 查询列表。
     */
    List<RecommendationFeedback> listByImpressionId(Long impressionId);

    /**
     * 根据 order_id 查询列表。
     */
    List<RecommendationFeedback> listByOrderId(Long orderId);
}