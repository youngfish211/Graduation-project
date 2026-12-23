package com.tradculture.dao.event.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.event.EventRegistrationDao;
import com.tradculture.entity.event.EventRegistration;
import com.tradculture.mapper.event.EventRegistrationMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 活动报名记录 数据访问实现。
 */
@Repository
public class EventRegistrationDaoImpl extends BaseDaoImpl<EventRegistrationMapper, EventRegistration> implements EventRegistrationDao {

    /**
     * 根据 event_id 查询列表。
     */
    @Override
    public List<EventRegistration> listByEventId(Long eventId) {
        return list(new LambdaQueryWrapper<EventRegistration>()
                            .eq(EventRegistration::getEventId, eventId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<EventRegistration> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<EventRegistration>()
                            .eq(EventRegistration::getUserId, userId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<EventRegistration> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<EventRegistration>()
                            .eq(EventRegistration::getStatus, status));
    }
}