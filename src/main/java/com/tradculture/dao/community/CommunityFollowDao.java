package com.tradculture.dao.community;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.community.CommunityFollow;
import java.util.List;

/**
 * 用户关注关系 数据访问接口。
 */
public interface CommunityFollowDao extends BaseDao<CommunityFollow> {

    /**
     * 根据 follower_id 查询列表。
     */
    List<CommunityFollow> listByFollowerId(Long followerId);

    /**
     * 根据 followee_id 查询列表。
     */
    List<CommunityFollow> listByFolloweeId(Long followeeId);
}