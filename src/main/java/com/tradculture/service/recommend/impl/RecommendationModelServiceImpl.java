package com.tradculture.service.recommend.impl;

import com.tradculture.dao.recommend.RecommendationModelDao;
import com.tradculture.entity.recommend.RecommendationModel;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recommend.RecommendationModelService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 推荐算法版本、参数和上线记录 业务服务实现。
 */
@Service
public class RecommendationModelServiceImpl extends BaseServiceImpl<RecommendationModelDao, RecommendationModel> implements RecommendationModelService {

    @Override
    public List<RecommendationModel> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}