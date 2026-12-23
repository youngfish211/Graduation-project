package com.tradculture.dao.recommend.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recommend.UserInterestDao;
import com.tradculture.entity.recommend.UserInterest;
import com.tradculture.mapper.recommend.UserInterestMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户兴趣权重 数据访问实现。
 */
@Repository
public class UserInterestDaoImpl extends BaseDaoImpl<UserInterestMapper, UserInterest> implements UserInterestDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserInterest> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserInterest>()
                            .eq(UserInterest::getUserId, userId));
    }
}