package com.tradculture.dao.community.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.community.CommunityCommentDao;
import com.tradculture.entity.community.CommunityComment;
import com.tradculture.mapper.community.CommunityCommentMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 动态评论及回复 数据访问实现。
 */
@Repository
public class CommunityCommentDaoImpl extends BaseDaoImpl<CommunityCommentMapper, CommunityComment> implements CommunityCommentDao {

    /**
     * 根据 post_id 查询列表。
     */
    @Override
    public List<CommunityComment> listByPostId(Long postId) {
        return list(new LambdaQueryWrapper<CommunityComment>()
                            .eq(CommunityComment::getPostId, postId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<CommunityComment> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<CommunityComment>()
                            .eq(CommunityComment::getUserId, userId));
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @Override
    public List<CommunityComment> listByParentId(Long parentId) {
        return list(new LambdaQueryWrapper<CommunityComment>()
                            .eq(CommunityComment::getParentId, parentId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<CommunityComment> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<CommunityComment>()
                            .eq(CommunityComment::getStatus, status));
    }
}