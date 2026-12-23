package com.tradculture.service.recommend;

import com.tradculture.entity.recommend.UserInterest;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 用户兴趣权重 业务服务接口。
 */
public interface UserInterestService extends BaseService<UserInterest> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserInterest> listByUserId(Long userId);
}