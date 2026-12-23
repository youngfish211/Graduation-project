package com.tradculture.dao.recommend.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recommend.RecommendationFeedbackDao;
import com.tradculture.entity.recommend.RecommendationFeedback;
import com.tradculture.mapper.recommend.RecommendationFeedbackMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 推荐反馈，与曝光记录关联 数据访问实现。
 */
@Repository
public class RecommendationFeedbackDaoImpl extends BaseDaoImpl<RecommendationFeedbackMapper, RecommendationFeedback> implements RecommendationFeedbackDao {

    /**
     * 根据 impression_id 查询列表。
     */
    @Override
    public List<RecommendationFeedback> listByImpressionId(Long impressionId) {
        return list(new LambdaQueryWrapper<RecommendationFeedback>()
                            .eq(RecommendationFeedback::getImpressionId, impressionId));
    }

    /**
     * 根据 order_id 查询列表。
     */
    @Override
    public List<RecommendationFeedback> listByOrderId(Long orderId) {
        return list(new LambdaQueryWrapper<RecommendationFeedback>()
                            .eq(RecommendationFeedback::getOrderId, orderId));
    }
}