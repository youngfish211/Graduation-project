package com.tradculture.service.community.impl;

import com.tradculture.dao.community.CommunityPostDao;
import com.tradculture.entity.community.CommunityPost;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.community.CommunityPostService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 用户动态主体 业务服务实现。
 */
@Service
public class CommunityPostServiceImpl extends BaseServiceImpl<CommunityPostDao, CommunityPost> implements CommunityPostService {

    @Override
    public List<CommunityPost> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<CommunityPost> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}