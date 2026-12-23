package com.tradculture.service.event.impl;

import com.tradculture.dao.event.EventReviewDao;
import com.tradculture.entity.event.EventReview;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.event.EventReviewService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 活动评价 业务服务实现。
 */
@Service
public class EventReviewServiceImpl extends BaseServiceImpl<EventReviewDao, EventReview> implements EventReviewService {

    @Override
    public List<EventReview> listByEventId(Long eventId) {
        return baseDao.listByEventId(eventId);
    }

    @Override
    public List<EventReview> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}