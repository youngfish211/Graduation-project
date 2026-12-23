package com.tradculture.dao.community.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.community.CommunityFollowDao;
import com.tradculture.entity.community.CommunityFollow;
import com.tradculture.mapper.community.CommunityFollowMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户关注关系 数据访问实现。
 */
@Repository
public class CommunityFollowDaoImpl extends BaseDaoImpl<CommunityFollowMapper, CommunityFollow> implements CommunityFollowDao {

    /**
     * 根据 follower_id 查询列表。
     */
    @Override
    public List<CommunityFollow> listByFollowerId(Long followerId) {
        return list(new LambdaQueryWrapper<CommunityFollow>()
                            .eq(CommunityFollow::getFollowerId, followerId));
    }

    /**
     * 根据 followee_id 查询列表。
     */
    @Override
    public List<CommunityFollow> listByFolloweeId(Long followeeId) {
        return list(new LambdaQueryWrapper<CommunityFollow>()
                            .eq(CommunityFollow::getFolloweeId, followeeId));
    }
}