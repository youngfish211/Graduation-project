package com.tradculture.dao.expert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.expert.ExpertProfileDao;
import com.tradculture.entity.expert.ExpertProfile;
import com.tradculture.mapper.expert.ExpertProfileMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 认证通过后的专家公开档案 数据访问实现。
 */
@Repository
public class ExpertProfileDaoImpl extends BaseDaoImpl<ExpertProfileMapper, ExpertProfile> implements ExpertProfileDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<ExpertProfile> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<ExpertProfile>()
                            .eq(ExpertProfile::getUserId, userId));
    }
}