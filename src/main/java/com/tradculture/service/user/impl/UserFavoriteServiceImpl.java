package com.tradculture.service.user.impl;

import com.tradculture.dao.user.UserFavoriteDao;
import com.tradculture.entity.user.UserFavorite;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.user.UserFavoriteService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 统一收藏表，多态关联由业务层校验 业务服务实现。
 */
@Service
public class UserFavoriteServiceImpl extends BaseServiceImpl<UserFavoriteDao, UserFavorite> implements UserFavoriteService {

    @Override
    public List<UserFavorite> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<UserFavorite> listByTarget(String targetType, Long targetId) {
        return baseDao.listByTarget(targetType, targetId);
    }
}