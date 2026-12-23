package com.tradculture.dao.marketing;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.marketing.Promotion;
import java.util.List;

/**
 * 限时折扣、满减等活动规则 数据访问接口。
 */
public interface PromotionDao extends BaseDao<Promotion> {

    /**
     * 根据状态查询列表。
     */
    List<Promotion> listByStatus(Integer status);
}