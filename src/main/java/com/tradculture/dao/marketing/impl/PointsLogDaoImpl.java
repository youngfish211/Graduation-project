package com.tradculture.dao.marketing.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.marketing.PointsLogDao;
import com.tradculture.entity.marketing.PointsLog;
import com.tradculture.mapper.marketing.PointsLogMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 积分变动流水，余额可由流水核对 数据访问实现。
 */
@Repository
public class PointsLogDaoImpl extends BaseDaoImpl<PointsLogMapper, PointsLog> implements PointsLogDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<PointsLog> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<PointsLog>()
                            .eq(PointsLog::getUserId, userId));
    }
}