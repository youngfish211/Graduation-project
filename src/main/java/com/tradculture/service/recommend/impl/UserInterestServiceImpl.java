package com.tradculture.service.recommend.impl;

import com.tradculture.dao.recommend.UserInterestDao;
import com.tradculture.entity.recommend.UserInterest;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recommend.UserInterestService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 用户兴趣权重 业务服务实现。
 */
@Service
public class UserInterestServiceImpl extends BaseServiceImpl<UserInterestDao, UserInterest> implements UserInterestService {

    @Override
    public List<UserInterest> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}