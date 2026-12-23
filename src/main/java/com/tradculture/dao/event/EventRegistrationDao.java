package com.tradculture.dao.event;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.event.EventRegistration;
import java.util.List;

/**
 * 活动报名记录 数据访问接口。
 */
public interface EventRegistrationDao extends BaseDao<EventRegistration> {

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