package com.tradculture.service.event;

import com.tradculture.entity.event.EventRegistration;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 活动报名记录 业务服务接口。
 */
public interface EventRegistrationService extends BaseService<EventRegistration> {

    /**
     * 根据 event_id 查询列表。
     */
    List<EventRegistration> listByEventId(Long eventId);

    /**
     * 根据 user_id 查询列表。
     */
    List<EventRegistration> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<EventRegistration> listByStatus(Integer status);
}