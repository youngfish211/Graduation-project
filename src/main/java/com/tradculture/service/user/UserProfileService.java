package com.tradculture.service.user;

import com.tradculture.entity.user.UserProfile;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 个人资料扩展表 业务服务接口。
 */
public interface UserProfileService extends BaseService<UserProfile> {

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