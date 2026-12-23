package com.tradculture.service.recommend;

import com.tradculture.entity.recommend.UserBehavior;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 行为事件明细，高频日志可按月分区或归档 业务服务接口。
 */
public interface UserBehaviorService extends BaseService<UserBehavior> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserBehavior> listByUserId(Long userId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<UserBehavior> listByTarget(String targetType, Long targetId);
}