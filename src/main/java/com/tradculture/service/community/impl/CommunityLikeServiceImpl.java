package com.tradculture.service.community.impl;

import com.tradculture.dao.community.CommunityLikeDao;
import com.tradculture.entity.community.CommunityLike;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.community.CommunityLikeService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 动态/评论点赞关系，多态关联 业务服务实现。
 */
@Service
public class CommunityLikeServiceImpl extends BaseServiceImpl<CommunityLikeDao, CommunityLike> implements CommunityLikeService {

    @Override
    public List<CommunityLike> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<CommunityLike> listByTarget(String targetType, Long targetId) {
        return baseDao.listByTarget(targetType, targetId);
    }
}