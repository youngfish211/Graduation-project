package com.tradculture.dao.recommend;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recommend.UserBehavior;
import java.util.List;

/**
 * 行为事件明细，高频日志可按月分区或归档 数据访问接口。
 */
public interface UserBehaviorDao extends BaseDao<UserBehavior> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserBehavior> listByUserId(Long userId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<UserBehavior> listByTarget(String targetType, Long targetId);
}