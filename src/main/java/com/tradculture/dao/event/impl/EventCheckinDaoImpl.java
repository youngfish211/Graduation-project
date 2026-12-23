package com.tradculture.dao.event.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.event.EventCheckinDao;
import com.tradculture.entity.event.EventCheckin;
import com.tradculture.mapper.event.EventCheckinMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 签到记录，二维码应使用一次性或限时凭证 数据访问实现。
 */
@Repository
public class EventCheckinDaoImpl extends BaseDaoImpl<EventCheckinMapper, EventCheckin> implements EventCheckinDao {

    /**
     * 根据 registration_id 查询列表。
     */
    @Override
    public List<EventCheckin> listByRegistrationId(Long registrationId) {
        return list(new LambdaQueryWrapper<EventCheckin>()
                            .eq(EventCheckin::getRegistrationId, registrationId));
    }

    /**
     * 根据 operator_id 查询列表。
     */
    @Override
    public List<EventCheckin> listByOperatorId(Long operatorId) {
        return list(new LambdaQueryWrapper<EventCheckin>()
                            .eq(EventCheckin::getOperatorId, operatorId));
    }

    /**
     * 根据 checkin_code 查询单条记录。
     */
    @Override
    public EventCheckin getByCheckinCode(String checkinCode) {
        return getOne(new LambdaQueryWrapper<EventCheckin>()
                            .eq(EventCheckin::getCheckinCode, checkinCode), false);
    }
}