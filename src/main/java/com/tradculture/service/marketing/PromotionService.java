package com.tradculture.service.marketing;

import com.tradculture.entity.marketing.Promotion;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 限时折扣、满减等活动规则 业务服务接口。
 */
public interface PromotionService extends BaseService<Promotion> {

    /**
     * 根据状态查询列表。
     */
    List<Promotion> listByStatus(Integer status);
}