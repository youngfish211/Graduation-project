package com.tradculture.dao.recommend;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recommend.UserInterest;
import java.util.List;

/**
 * 用户兴趣权重 数据访问接口。
 */
public interface UserInterestDao extends BaseDao<UserInterest> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserInterest> listByUserId(Long userId);
}