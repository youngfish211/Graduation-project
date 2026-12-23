package com.tradculture.dao.user.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.user.UserProfileDao;
import com.tradculture.entity.user.UserProfile;
import com.tradculture.mapper.user.UserProfileMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 个人资料扩展表 数据访问实现。
 */
@Repository
public class UserProfileDaoImpl extends BaseDaoImpl<UserProfileMapper, UserProfile> implements UserProfileDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserProfile> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserProfile>()
                            .eq(UserProfile::getUserId, userId));
    }

    /**
     * 根据 avatar_file_id 查询列表。
     */
    @Override
    public List<UserProfile> listByAvatarFileId(Long avatarFileId) {
        return list(new LambdaQueryWrapper<UserProfile>()
                            .eq(UserProfile::getAvatarFileId, avatarFileId));
    }

    /**
     * 根据 region_id 查询列表。
     */
    @Override
    public List<UserProfile> listByRegionId(Long regionId) {
        return list(new LambdaQueryWrapper<UserProfile>()
                            .eq(UserProfile::getRegionId, regionId));
    }
}