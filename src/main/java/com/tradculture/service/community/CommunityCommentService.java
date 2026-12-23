package com.tradculture.service.community;

import com.tradculture.entity.community.CommunityComment;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 动态评论及回复 业务服务接口。
 */
public interface CommunityCommentService extends BaseService<CommunityComment> {

    /**
     * 根据 post_id 查询列表。
     */
    List<CommunityComment> listByPostId(Long postId);

    /**
     * 根据 user_id 查询列表。
     */
    List<CommunityComment> listByUserId(Long userId);

    /**
     * 根据 parent_id 查询列表。
     */
    List<CommunityComment> listByParentId(Long parentId);

    /**
     * 根据状态查询列表。
     */
    List<CommunityComment> listByStatus(Integer status);
}