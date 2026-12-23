package com.tradculture.service.event.impl;

import com.tradculture.dao.event.EventRegistrationDao;
import com.tradculture.entity.event.EventRegistration;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.event.EventRegistrationService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 活动报名记录 业务服务实现。
 */
@Service
public class EventRegistrationServiceImpl extends BaseServiceImpl<EventRegistrationDao, EventRegistration> implements EventRegistrationService {

    @Override
    public List<EventRegistration> listByEventId(Long eventId) {
        return baseDao.listByEventId(eventId);
    }

    @Override
    public List<EventRegistration> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<EventRegistration> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}