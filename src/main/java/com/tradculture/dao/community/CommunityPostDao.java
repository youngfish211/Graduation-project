package com.tradculture.dao.community;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.community.CommunityPost;
import java.util.List;

/**
 * 用户动态主体 数据访问接口。
 */
public interface CommunityPostDao extends BaseDao<CommunityPost> {

    /**
     * 根据 user_id 查询列表。
     */
    List<CommunityPost> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<CommunityPost> listByStatus(Integer status);
}