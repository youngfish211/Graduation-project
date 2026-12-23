package com.tradculture.dao.event.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.event.EventReviewDao;
import com.tradculture.entity.event.EventReview;
import com.tradculture.mapper.event.EventReviewMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 活动评价 数据访问实现。
 */
@Repository
public class EventReviewDaoImpl extends BaseDaoImpl<EventReviewMapper, EventReview> implements EventReviewDao {

    /**
     * 根据 event_id 查询列表。
     */
    @Override
    public List<EventReview> listByEventId(Long eventId) {
        return list(new LambdaQueryWrapper<EventReview>()
                            .eq(EventReview::getEventId, eventId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<EventReview> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<EventReview>()
                            .eq(EventReview::getUserId, userId));
    }
}