package com.tradculture.dao.expert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.expert.ExpertApplicationDao;
import com.tradculture.entity.expert.ExpertApplication;
import com.tradculture.mapper.expert.ExpertApplicationMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 专家申请记录 数据访问实现。
 */
@Repository
public class ExpertApplicationDaoImpl extends BaseDaoImpl<ExpertApplicationMapper, ExpertApplication> implements ExpertApplicationDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<ExpertApplication> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<ExpertApplication>()
                            .eq(ExpertApplication::getUserId, userId));
    }

    /**
     * 根据 reviewer_id 查询列表。
     */
    @Override
    public List<ExpertApplication> listByReviewerId(Long reviewerId) {
        return list(new LambdaQueryWrapper<ExpertApplication>()
                            .eq(ExpertApplication::getReviewerId, reviewerId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<ExpertApplication> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<ExpertApplication>()
                            .eq(ExpertApplication::getStatus, status));
    }
}