package com.tradculture.service.event;

import com.tradculture.entity.event.EventCheckin;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 签到记录，二维码应使用一次性或限时凭证 业务服务接口。
 */
public interface EventCheckinService extends BaseService<EventCheckin> {

    /**
     * 根据 registration_id 查询列表。
     */
    List<EventCheckin> listByRegistrationId(Long registrationId);

    /**
     * 根据 operator_id 查询列表。
     */
    List<EventCheckin> listByOperatorId(Long operatorId);

    /**
     * 根据 checkin_code 查询单条记录。
     */
    EventCheckin getByCheckinCode(String checkinCode);
}