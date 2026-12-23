package com.tradculture.service.expert.impl;

import com.tradculture.dao.expert.ExpertProfileDao;
import com.tradculture.entity.expert.ExpertProfile;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.expert.ExpertProfileService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 认证通过后的专家公开档案 业务服务实现。
 */
@Service
public class ExpertProfileServiceImpl extends BaseServiceImpl<ExpertProfileDao, ExpertProfile> implements ExpertProfileService {

    @Override
    public List<ExpertProfile> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}