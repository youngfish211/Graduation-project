package com.tradculture.service.community.impl;

import com.tradculture.dao.community.CommunityCommentDao;
import com.tradculture.entity.community.CommunityComment;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.community.CommunityCommentService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 动态评论及回复 业务服务实现。
 */
@Service
public class CommunityCommentServiceImpl extends BaseServiceImpl<CommunityCommentDao, CommunityComment> implements CommunityCommentService {

    @Override
    public List<CommunityComment> listByPostId(Long postId) {
        return baseDao.listByPostId(postId);
    }

    @Override
    public List<CommunityComment> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<CommunityComment> listByParentId(Long parentId) {
        return baseDao.listByParentId(parentId);
    }

    @Override
    public List<CommunityComment> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}