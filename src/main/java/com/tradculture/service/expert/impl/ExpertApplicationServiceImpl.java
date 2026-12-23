package com.tradculture.service.expert.impl;

import com.tradculture.dao.expert.ExpertApplicationDao;
import com.tradculture.entity.expert.ExpertApplication;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.expert.ExpertApplicationService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 专家申请记录 业务服务实现。
 */
@Service
public class ExpertApplicationServiceImpl extends BaseServiceImpl<ExpertApplicationDao, ExpertApplication> implements ExpertApplicationService {

    @Override
    public List<ExpertApplication> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<ExpertApplication> listByReviewerId(Long reviewerId) {
        return baseDao.listByReviewerId(reviewerId);
    }

    @Override
    public List<ExpertApplication> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}