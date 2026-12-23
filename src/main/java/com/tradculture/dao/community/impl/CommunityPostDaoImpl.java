package com.tradculture.dao.community.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.community.CommunityPostDao;
import com.tradculture.entity.community.CommunityPost;
import com.tradculture.mapper.community.CommunityPostMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户动态主体 数据访问实现。
 */
@Repository
public class CommunityPostDaoImpl extends BaseDaoImpl<CommunityPostMapper, CommunityPost> implements CommunityPostDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<CommunityPost> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<CommunityPost>()
                            .eq(CommunityPost::getUserId, userId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<CommunityPost> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<CommunityPost>()
                            .eq(CommunityPost::getStatus, status));
    }
}