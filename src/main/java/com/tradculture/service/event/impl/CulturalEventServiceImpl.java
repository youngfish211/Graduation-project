package com.tradculture.service.event.impl;

import com.tradculture.dao.event.CulturalEventDao;
import com.tradculture.entity.event.CulturalEvent;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.event.CulturalEventService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化活动信息 业务服务实现。
 */
@Service
public class CulturalEventServiceImpl extends BaseServiceImpl<CulturalEventDao, CulturalEvent> implements CulturalEventService {

    @Override
    public List<CulturalEvent> listByCategoryId(Long categoryId) {
        return baseDao.listByCategoryId(categoryId);
    }

    @Override
    public List<CulturalEvent> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}