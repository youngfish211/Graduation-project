package com.tradculture.service.community.impl;

import com.tradculture.dao.community.CommunityFollowDao;
import com.tradculture.entity.community.CommunityFollow;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.community.CommunityFollowService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 用户关注关系 业务服务实现。
 */
@Service
public class CommunityFollowServiceImpl extends BaseServiceImpl<CommunityFollowDao, CommunityFollow> implements CommunityFollowService {

    @Override
    public List<CommunityFollow> listByFollowerId(Long followerId) {
        return baseDao.listByFollowerId(followerId);
    }

    @Override
    public List<CommunityFollow> listByFolloweeId(Long followeeId) {
        return baseDao.listByFolloweeId(followeeId);
    }
}