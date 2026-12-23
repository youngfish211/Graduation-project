package com.tradculture.dao.recommend;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recommend.RecommendationModel;
import java.util.List;

/**
 * 推荐算法版本、参数和上线记录 数据访问接口。
 */
public interface RecommendationModelDao extends BaseDao<RecommendationModel> {

    /**
     * 根据状态查询列表。
     */
    List<RecommendationModel> listByStatus(Integer status);
}