package com.tradculture.service.event.impl;

import com.tradculture.dao.event.EventCheckinDao;
import com.tradculture.entity.event.EventCheckin;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.event.EventCheckinService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 签到记录，二维码应使用一次性或限时凭证 业务服务实现。
 */
@Service
public class EventCheckinServiceImpl extends BaseServiceImpl<EventCheckinDao, EventCheckin> implements EventCheckinService {

    @Override
    public List<EventCheckin> listByRegistrationId(Long registrationId) {
        return baseDao.listByRegistrationId(registrationId);
    }

    @Override
    public List<EventCheckin> listByOperatorId(Long operatorId) {
        return baseDao.listByOperatorId(operatorId);
    }

    @Override
    public EventCheckin getByCheckinCode(String checkinCode) {
        return baseDao.getByCheckinCode(checkinCode);
    }
}