package com.tradculture.dao.event.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.event.CulturalEventDao;
import com.tradculture.entity.event.CulturalEvent;
import com.tradculture.mapper.event.CulturalEventMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化活动信息 数据访问实现。
 */
@Repository
public class CulturalEventDaoImpl extends BaseDaoImpl<CulturalEventMapper, CulturalEvent> implements CulturalEventDao {

    /**
     * 根据 category_id 查询列表。
     */
    @Override
    public List<CulturalEvent> listByCategoryId(Long categoryId) {
        return list(new LambdaQueryWrapper<CulturalEvent>()
                            .eq(CulturalEvent::getCategoryId, categoryId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<CulturalEvent> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<CulturalEvent>()
                            .eq(CulturalEvent::getStatus, status));
    }
}