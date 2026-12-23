package com.tradculture.service.marketing.impl;

import com.tradculture.dao.marketing.PointsLogDao;
import com.tradculture.entity.marketing.PointsLog;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.marketing.PointsLogService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 积分变动流水，余额可由流水核对 业务服务实现。
 */
@Service
public class PointsLogServiceImpl extends BaseServiceImpl<PointsLogDao, PointsLog> implements PointsLogService {

    @Override
    public List<PointsLog> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}