package com.tradculture.service.community;

import com.tradculture.entity.community.CommunityLike;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 动态/评论点赞关系，多态关联 业务服务接口。
 */
public interface CommunityLikeService extends BaseService<CommunityLike> {

    /**
     * 根据 user_id 查询列表。
     */
    List<CommunityLike> listByUserId(Long userId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<CommunityLike> listByTarget(String targetType, Long targetId);
}