package com.tradculture.dao.user.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.user.UserFavoriteDao;
import com.tradculture.entity.user.UserFavorite;
import com.tradculture.mapper.user.UserFavoriteMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 统一收藏表，多态关联由业务层校验 数据访问实现。
 */
@Repository
public class UserFavoriteDaoImpl extends BaseDaoImpl<UserFavoriteMapper, UserFavorite> implements UserFavoriteDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserFavorite> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserFavorite>()
                            .eq(UserFavorite::getUserId, userId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @Override
    public List<UserFavorite> listByTarget(String targetType, Long targetId) {
        return list(new LambdaQueryWrapper<UserFavorite>()
                            .eq(UserFavorite::getTargetType, targetType)
                            .eq(UserFavorite::getTargetId, targetId));
    }
}