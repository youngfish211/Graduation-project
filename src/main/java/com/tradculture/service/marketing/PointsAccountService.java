package com.tradculture.service.marketing;

import com.tradculture.entity.marketing.PointsAccount;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 积分账户余额 业务服务接口。
 */
public interface PointsAccountService extends BaseService<PointsAccount> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PointsAccount> listByUserId(Long userId);
}