package com.tradculture.service.recommend;

import com.tradculture.entity.recommend.RecommendationImpression;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 推荐曝光明细 业务服务接口。
 */
public interface RecommendationImpressionService extends BaseService<RecommendationImpression> {

    /**
     * 根据 user_id 查询列表。
     */
    List<RecommendationImpression> listByUserId(Long userId);

    /**
     * 根据 model_version_id 查询列表。
     */
    List<RecommendationImpression> listByModelVersionId(Long modelVersionId);
}