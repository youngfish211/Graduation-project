package com.tradculture.dao.recommend.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recommend.RecommendationImpressionDao;
import com.tradculture.entity.recommend.RecommendationImpression;
import com.tradculture.mapper.recommend.RecommendationImpressionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 推荐曝光明细 数据访问实现。
 */
@Repository
public class RecommendationImpressionDaoImpl extends BaseDaoImpl<RecommendationImpressionMapper, RecommendationImpression> implements RecommendationImpressionDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<RecommendationImpression> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<RecommendationImpression>()
                            .eq(RecommendationImpression::getUserId, userId));
    }

    /**
     * 根据 model_version_id 查询列表。
     */
    @Override
    public List<RecommendationImpression> listByModelVersionId(Long modelVersionId) {
        return list(new LambdaQueryWrapper<RecommendationImpression>()
                            .eq(RecommendationImpression::getModelVersionId, modelVersionId));
    }
}