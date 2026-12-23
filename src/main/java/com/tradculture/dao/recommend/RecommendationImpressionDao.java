package com.tradculture.dao.recommend;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recommend.RecommendationImpression;
import java.util.List;

/**
 * 推荐曝光明细 数据访问接口。
 */
public interface RecommendationImpressionDao extends BaseDao<RecommendationImpression> {

    /**
     * 根据 user_id 查询列表。
     */
    List<RecommendationImpression> listByUserId(Long userId);

    /**
     * 根据 model_version_id 查询列表。
     */
    List<RecommendationImpression> listByModelVersionId(Long modelVersionId);
}