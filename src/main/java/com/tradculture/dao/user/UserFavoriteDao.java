package com.tradculture.dao.user;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.user.UserFavorite;
import java.util.List;

/**
 * 统一收藏表，多态关联由业务层校验 数据访问接口。
 */
public interface UserFavoriteDao extends BaseDao<UserFavorite> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserFavorite> listByUserId(Long userId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<UserFavorite> listByTarget(String targetType, Long targetId);
}