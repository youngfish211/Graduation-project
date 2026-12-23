package com.tradculture.dao.marketing;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.marketing.PointsLog;
import java.util.List;

/**
 * 积分变动流水，余额可由流水核对 数据访问接口。
 */
public interface PointsLogDao extends BaseDao<PointsLog> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PointsLog> listByUserId(Long userId);
}