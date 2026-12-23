package com.tradculture.service.marketing;

import com.tradculture.entity.marketing.PointsLog;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 积分变动流水，余额可由流水核对 业务服务接口。
 */
public interface PointsLogService extends BaseService<PointsLog> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PointsLog> listByUserId(Long userId);
}