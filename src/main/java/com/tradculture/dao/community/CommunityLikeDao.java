package com.tradculture.dao.community;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.community.CommunityLike;
import java.util.List;

/**
 * 动态/评论点赞关系，多态关联 数据访问接口。
 */
public interface CommunityLikeDao extends BaseDao<CommunityLike> {

    /**
     * 根据 user_id 查询列表。
     */
    List<CommunityLike> listByUserId(Long userId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<CommunityLike> listByTarget(String targetType, Long targetId);
}