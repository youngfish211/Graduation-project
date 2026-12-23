package com.tradculture.dao.marketing;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.marketing.PointsAccount;
import java.util.List;

/**
 * 积分账户余额 数据访问接口。
 */
public interface PointsAccountDao extends BaseDao<PointsAccount> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PointsAccount> listByUserId(Long userId);
}