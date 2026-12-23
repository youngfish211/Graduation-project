package com.tradculture.dao.event;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.event.EventReview;
import java.util.List;

/**
 * 活动评价 数据访问接口。
 */
public interface EventReviewDao extends BaseDao<EventReview> {

    /**
     * 根据 event_id 查询列表。
     */
    List<EventReview> listByEventId(Long eventId);

    /**
     * 根据 user_id 查询列表。
     */
    List<EventReview> listByUserId(Long userId);
}