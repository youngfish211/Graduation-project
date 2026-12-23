package com.tradculture.dao.user;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.user.UserProfile;
import java.util.List;

/**
 * 个人资料扩展表 数据访问接口。
 */
public interface UserProfileDao extends BaseDao<UserProfile> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserProfile> listByUserId(Long userId);

    /**
     * 根据 avatar_file_id 查询列表。
     */
    List<UserProfile> listByAvatarFileId(Long avatarFileId);

    /**
     * 根据 region_id 查询列表。
     */
    List<UserProfile> listByRegionId(Long regionId);
}