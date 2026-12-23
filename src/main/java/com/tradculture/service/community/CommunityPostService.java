package com.tradculture.service.community;

import com.tradculture.entity.community.CommunityPost;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 用户动态主体 业务服务接口。
 */
public interface CommunityPostService extends BaseService<CommunityPost> {

    /**
     * 根据 user_id 查询列表。
     */
    List<CommunityPost> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<CommunityPost> listByStatus(Integer status);
}