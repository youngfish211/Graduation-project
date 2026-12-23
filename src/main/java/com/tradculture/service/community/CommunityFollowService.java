package com.tradculture.service.community;

import com.tradculture.entity.community.CommunityFollow;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 用户关注关系 业务服务接口。
 */
public interface CommunityFollowService extends BaseService<CommunityFollow> {

    /**
     * 根据 follower_id 查询列表。
     */
    List<CommunityFollow> listByFollowerId(Long followerId);

    /**
     * 根据 followee_id 查询列表。
     */
    List<CommunityFollow> listByFolloweeId(Long followeeId);
}