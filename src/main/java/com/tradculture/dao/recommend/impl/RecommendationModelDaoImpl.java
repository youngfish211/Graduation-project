package com.tradculture.dao.recommend.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recommend.RecommendationModelDao;
import com.tradculture.entity.recommend.RecommendationModel;
import com.tradculture.mapper.recommend.RecommendationModelMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 推荐算法版本、参数和上线记录 数据访问实现。
 */
@Repository
public class RecommendationModelDaoImpl extends BaseDaoImpl<RecommendationModelMapper, RecommendationModel> implements RecommendationModelDao {

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<RecommendationModel> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<RecommendationModel>()
                            .eq(RecommendationModel::getStatus, status));
    }
}