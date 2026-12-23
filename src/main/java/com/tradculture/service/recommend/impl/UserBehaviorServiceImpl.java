package com.tradculture.service.recommend.impl;

import com.tradculture.dao.recommend.UserBehaviorDao;
import com.tradculture.entity.recommend.UserBehavior;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recommend.UserBehaviorService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 行为事件明细，高频日志可按月分区或归档 业务服务实现。
 */
@Service
public class UserBehaviorServiceImpl extends BaseServiceImpl<UserBehaviorDao, UserBehavior> implements UserBehaviorService {

    @Override
    public List<UserBehavior> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<UserBehavior> listByTarget(String targetType, Long targetId) {
        return baseDao.listByTarget(targetType, targetId);
    }
}