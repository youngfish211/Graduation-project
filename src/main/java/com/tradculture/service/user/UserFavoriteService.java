package com.tradculture.service.user;

import com.tradculture.entity.user.UserFavorite;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 统一收藏表，多态关联由业务层校验 业务服务接口。
 */
public interface UserFavoriteService extends BaseService<UserFavorite> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserFavorite> listByUserId(Long userId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<UserFavorite> listByTarget(String targetType, Long targetId);
}