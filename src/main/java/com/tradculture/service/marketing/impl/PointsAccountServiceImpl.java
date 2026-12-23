package com.tradculture.service.marketing.impl;

import com.tradculture.dao.marketing.PointsAccountDao;
import com.tradculture.entity.marketing.PointsAccount;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.marketing.PointsAccountService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 积分账户余额 业务服务实现。
 */
@Service
public class PointsAccountServiceImpl extends BaseServiceImpl<PointsAccountDao, PointsAccount> implements PointsAccountService {

    @Override
    public List<PointsAccount> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}