package com.tradculture.dao.community.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.community.CommunityLikeDao;
import com.tradculture.entity.community.CommunityLike;
import com.tradculture.mapper.community.CommunityLikeMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 动态/评论点赞关系，多态关联 数据访问实现。
 */
@Repository
public class CommunityLikeDaoImpl extends BaseDaoImpl<CommunityLikeMapper, CommunityLike> implements CommunityLikeDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<CommunityLike> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<CommunityLike>()
                            .eq(CommunityLike::getUserId, userId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @Override
    public List<CommunityLike> listByTarget(String targetType, Long targetId) {
        return list(new LambdaQueryWrapper<CommunityLike>()
                            .eq(CommunityLike::getTargetType, targetType)
                            .eq(CommunityLike::getTargetId, targetId));
    }
}