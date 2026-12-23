package com.tradculture.service.event;

import com.tradculture.entity.event.EventReview;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 活动评价 业务服务接口。
 */
public interface EventReviewService extends BaseService<EventReview> {

    /**
     * 根据 event_id 查询列表。
     */
    List<EventReview> listByEventId(Long eventId);

    /**
     * 根据 user_id 查询列表。
     */
    List<EventReview> listByUserId(Long userId);
}