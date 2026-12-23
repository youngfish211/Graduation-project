package com.tradculture.service.user.impl;

import com.tradculture.dao.user.UserProfileDao;
import com.tradculture.entity.user.UserProfile;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.user.UserProfileService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 个人资料扩展表 业务服务实现。
 */
@Service
public class UserProfileServiceImpl extends BaseServiceImpl<UserProfileDao, UserProfile> implements UserProfileService {

    @Override
    public List<UserProfile> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<UserProfile> listByAvatarFileId(Long avatarFileId) {
        return baseDao.listByAvatarFileId(avatarFileId);
    }

    @Override
    public List<UserProfile> listByRegionId(Long regionId) {
        return baseDao.listByRegionId(regionId);
    }
}