package com.tradculture.dao.recommend.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recommend.UserBehaviorDao;
import com.tradculture.entity.recommend.UserBehavior;
import com.tradculture.mapper.recommend.UserBehaviorMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 行为事件明细，高频日志可按月分区或归档 数据访问实现。
 */
@Repository
public class UserBehaviorDaoImpl extends BaseDaoImpl<UserBehaviorMapper, UserBehavior> implements UserBehaviorDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserBehavior> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserBehavior>()
                            .eq(UserBehavior::getUserId, userId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @Override
    public List<UserBehavior> listByTarget(String targetType, Long targetId) {
        return list(new LambdaQueryWrapper<UserBehavior>()
                            .eq(UserBehavior::getTargetType, targetType)
                            .eq(UserBehavior::getTargetId, targetId));
    }
}