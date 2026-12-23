package com.tradculture.service.recommend;

import com.tradculture.entity.recommend.RecommendationModel;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 推荐算法版本、参数和上线记录 业务服务接口。
 */
public interface RecommendationModelService extends BaseService<RecommendationModel> {

    /**
     * 根据状态查询列表。
     */
    List<RecommendationModel> listByStatus(Integer status);
}