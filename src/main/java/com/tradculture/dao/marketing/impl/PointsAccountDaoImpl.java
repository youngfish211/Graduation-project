package com.tradculture.dao.marketing.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.marketing.PointsAccountDao;
import com.tradculture.entity.marketing.PointsAccount;
import com.tradculture.mapper.marketing.PointsAccountMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 积分账户余额 数据访问实现。
 */
@Repository
public class PointsAccountDaoImpl extends BaseDaoImpl<PointsAccountMapper, PointsAccount> implements PointsAccountDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<PointsAccount> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<PointsAccount>()
                            .eq(PointsAccount::getUserId, userId));
    }
}