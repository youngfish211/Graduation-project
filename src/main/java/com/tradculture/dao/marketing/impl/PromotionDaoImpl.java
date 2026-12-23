package com.tradculture.dao.marketing.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.marketing.PromotionDao;
import com.tradculture.entity.marketing.Promotion;
import com.tradculture.mapper.marketing.PromotionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 限时折扣、满减等活动规则 数据访问实现。
 */
@Repository
public class PromotionDaoImpl extends BaseDaoImpl<PromotionMapper, Promotion> implements PromotionDao {

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Promotion> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Promotion>()
                            .eq(Promotion::getStatus, status));
    }
}